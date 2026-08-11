package com.entreunosyceros.suertecilla.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.entreunosyceros.suertecilla.DrawUiState
import com.entreunosyceros.suertecilla.R
import com.entreunosyceros.suertecilla.ui.components.BingoBall
import com.entreunosyceros.suertecilla.ui.theme.BingoRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: DrawUiState,
    onRangeFromChange: (Int) -> Unit,
    onRangeToChange: (Int) -> Unit,
    onOpenSettings: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.app_name),
                        modifier = Modifier.height(44.dp),
                        contentScale = ContentScale.Fit
                    )
                },
                actions = {
                    IconButton(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = stringResource(R.string.settings),
                            tint = colors.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colors.background,
                    titleContentColor = colors.onBackground
                )
            )
        },
        containerColor = colors.background
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            colors.background,
                            colors.surface,
                            colors.secondary.copy(alpha = 0.25f),
                            colors.background
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(8.dp))

                RangeInputs(
                    from = state.rangeFrom,
                    to = state.rangeTo,
                    enabled = !state.isShaking,
                    onFromChange = onRangeFromChange,
                    onToChange = onRangeToChange
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = stringResource(R.string.remaining, state.availableNumbers.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )

                Spacer(Modifier.height(28.dp))

                BingoBall(
                    number = state.currentNumber,
                    isShaking = state.isShaking,
                    reveal = state.showRevealAnimation
                )

                Spacer(Modifier.height(28.dp))

                Text(
                    text = if (state.isShaking) {
                        stringResource(R.string.shaking)
                    } else {
                        stringResource(R.string.shake_hint)
                    },
                    style = MaterialTheme.typography.titleLarge,
                    color = if (state.isShaking) colors.primary else colors.onBackground,
                    textAlign = TextAlign.Center
                )

                AnimatedVisibility(
                    visible = state.message != null,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Text(
                        text = state.message.orEmpty(),
                        modifier = Modifier.padding(top = 16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.error,
                        textAlign = TextAlign.Center
                    )
                }

                if (state.drawnHistory.isNotEmpty()) {
                    Spacer(Modifier.height(28.dp))
                    Text(
                        text = stringResource(R.string.drawn_history),
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.drawnHistory.take(20).forEach { n ->
                            HistoryChip(n)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RangeInputs(
    from: Int,
    to: Int,
    enabled: Boolean,
    onFromChange: (Int) -> Unit,
    onToChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        NumberField(
            label = stringResource(R.string.range_from),
            value = from,
            enabled = enabled,
            onValueChange = onFromChange,
            modifier = Modifier.weight(1f)
        )
        NumberField(
            label = stringResource(R.string.range_to),
            value = to,
            enabled = enabled,
            onValueChange = onToChange,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun NumberField(
    label: String,
    value: Int,
    enabled: Boolean,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    OutlinedTextField(
        value = value.toString(),
        onValueChange = { text ->
            val digits = text.filter { it.isDigit() }.take(4)
            onValueChange(digits.toIntOrNull() ?: 0)
        },
        label = { Text(label) },
        enabled = enabled,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.surfaceVariant,
            focusedLabelColor = colors.primary,
            unfocusedLabelColor = colors.onSurfaceVariant,
            focusedTextColor = colors.onBackground,
            unfocusedTextColor = colors.onBackground,
            cursorColor = colors.primary,
            disabledBorderColor = colors.surfaceVariant,
            disabledTextColor = colors.onBackground.copy(alpha = 0.6f),
            disabledLabelColor = colors.onSurfaceVariant
        ),
        modifier = modifier
    )
}

@Composable
private fun HistoryChip(number: Int) {
    Box(
        modifier = Modifier
            .background(
                Brush.radialGradient(listOf(Color(0xFFE57373), BingoRed)),
                CircleShape
            )
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .width(36.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            color = Color.White,
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center
        )
    }
}
