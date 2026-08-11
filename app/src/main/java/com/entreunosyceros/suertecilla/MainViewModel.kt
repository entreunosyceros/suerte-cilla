package com.entreunosyceros.suertecilla

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.entreunosyceros.suertecilla.util.SettingsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random

data class DrawUiState(
    val rangeFrom: Int = 1,
    val rangeTo: Int = 90,
    val removeDrawn: Boolean = false,
    val darkTheme: Boolean = true,
    val availableNumbers: List<Int> = (1..90).toList(),
    val drawnHistory: List<Int> = emptyList(),
    val currentNumber: Int? = null,
    val isShaking: Boolean = false,
    val showRevealAnimation: Boolean = false,
    val message: String? = null
)

class MainViewModel(
    private val settings: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DrawUiState())
    val uiState: StateFlow<DrawUiState> = _uiState.asStateFlow()

    /** Último número elegido durante la sacudida. */
    private var rollingPick: Int? = null
    private var rollingJob: Job? = null

    init {
        viewModelScope.launch {
            settings.removeDrawn.collect { enabled ->
                _uiState.update { it.copy(removeDrawn = enabled) }
            }
        }
        viewModelScope.launch {
            settings.darkTheme.collect { dark ->
                _uiState.update { it.copy(darkTheme = dark) }
            }
        }
        viewModelScope.launch {
            settings.rangeFrom.collect { from ->
                _uiState.update { state ->
                    if (state.rangeFrom != from) {
                        rebuildPool(state.copy(rangeFrom = from))
                    } else {
                        state
                    }
                }
            }
        }
        viewModelScope.launch {
            settings.rangeTo.collect { to ->
                _uiState.update { state ->
                    if (state.rangeTo != to) {
                        rebuildPool(state.copy(rangeTo = to))
                    } else {
                        state
                    }
                }
            }
        }
    }

    fun updateRangeFrom(value: Int) {
        val clamped = value.coerceIn(0, 9999)
        _uiState.update { rebuildPool(it.copy(rangeFrom = clamped, message = null)) }
        persistRange()
    }

    fun updateRangeTo(value: Int) {
        val clamped = value.coerceIn(0, 9999)
        _uiState.update { rebuildPool(it.copy(rangeTo = clamped, message = null)) }
        persistRange()
    }

    fun setRemoveDrawn(enabled: Boolean) {
        viewModelScope.launch { settings.setRemoveDrawn(enabled) }
        _uiState.update { state ->
            rebuildPool(state.copy(removeDrawn = enabled))
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch { settings.setDarkTheme(enabled) }
        _uiState.update { it.copy(darkTheme = enabled) }
    }

    fun resetPool() {
        stopRolling()
        rollingPick = null
        _uiState.update { state ->
            rebuildPool(
                state.copy(
                    drawnHistory = emptyList(),
                    currentNumber = null,
                    showRevealAnimation = false,
                    message = null
                )
            )
        }
    }

    /** Llamado en cada pico de sacudida: inicia/mantiene el sorteo continuo. */
    fun onShakeTick() {
        val state = _uiState.value
        if (state.availableNumbers.isEmpty()) {
            stopRolling()
            rollingPick = null
            _uiState.update {
                it.copy(
                    isShaking = false,
                    message = "No quedan números disponibles. Restablece el rango."
                )
            }
            return
        }

        if (rollingJob?.isActive == true) return

        rollingJob = viewModelScope.launch {
            _uiState.update {
                it.copy(isShaking = true, showRevealAnimation = false, message = null)
            }
            while (isActive) {
                val available = _uiState.value.availableNumbers
                if (available.isEmpty()) break
                val pick = available.random(Random.Default)
                rollingPick = pick
                _uiState.update {
                    it.copy(
                        isShaking = true,
                        currentNumber = pick,
                        showRevealAnimation = false
                    )
                }
                delay(60L)
            }
        }
    }

    fun onShakeEnded() {
        stopRolling()
        val state = _uiState.value
        if (!state.isShaking && rollingPick == null && state.currentNumber == null) return
        val result = rollingPick ?: state.currentNumber ?: return
        rollingPick = null

        val newAvailable = if (state.removeDrawn) {
            state.availableNumbers.filter { it != result }
        } else {
            state.availableNumbers
        }

        _uiState.update {
            it.copy(
                isShaking = false,
                currentNumber = result,
                availableNumbers = newAvailable,
                drawnHistory = listOf(result) + it.drawnHistory,
                showRevealAnimation = true,
                message = null
            )
        }
    }

    private fun stopRolling() {
        rollingJob?.cancel()
        rollingJob = null
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    private fun persistRange() {
        val state = _uiState.value
        viewModelScope.launch {
            settings.setRange(state.rangeFrom, state.rangeTo)
        }
    }

    private fun rebuildPool(state: DrawUiState): DrawUiState {
        if (state.rangeFrom > state.rangeTo) {
            return state.copy(
                availableNumbers = emptyList(),
                message = "El valor «desde» debe ser menor o igual que «hasta»"
            )
        }
        val full = (state.rangeFrom..state.rangeTo).toList()
        val remaining = if (state.removeDrawn) {
            full.filter { it !in state.drawnHistory }
        } else {
            full
        }
        return state.copy(availableNumbers = remaining)
    }

    class Factory(
        private val settings: SettingsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(settings) as T
        }
    }
}
