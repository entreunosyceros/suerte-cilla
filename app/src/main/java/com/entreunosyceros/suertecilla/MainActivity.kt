package com.entreunosyceros.suertecilla

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.entreunosyceros.suertecilla.ui.screens.AboutScreen
import com.entreunosyceros.suertecilla.ui.screens.HomeScreen
import com.entreunosyceros.suertecilla.ui.screens.SettingsScreen
import com.entreunosyceros.suertecilla.ui.theme.SuerteCillaTheme
import com.entreunosyceros.suertecilla.util.SettingsRepository
import com.entreunosyceros.suertecilla.util.ShakeDetector

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val settings = remember { SettingsRepository(context.applicationContext) }
            val viewModel: MainViewModel = viewModel(
                factory = MainViewModel.Factory(settings)
            )
            val state by viewModel.uiState.collectAsState()

            SuerteCillaTheme(darkTheme = state.darkTheme) {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                DisposableEffect(currentRoute) {
                    if (currentRoute != "home") {
                        return@DisposableEffect onDispose { }
                    }
                    val detector = ShakeDetector(
                        context = context,
                        onShakeActive = { viewModel.onShakeTick() },
                        onShakeEnded = { viewModel.onShakeEnded() }
                    )
                    detector.start()
                    onDispose { detector.stop() }
                }

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        HomeScreen(
                            state = state,
                            onRangeFromChange = viewModel::updateRangeFrom,
                            onRangeToChange = viewModel::updateRangeTo,
                            onOpenSettings = { navController.navigate("settings") }
                        )
                    }
                    composable("settings") {
                        SettingsScreen(
                            removeDrawn = state.removeDrawn,
                            darkTheme = state.darkTheme,
                            onRemoveDrawnChange = viewModel::setRemoveDrawn,
                            onDarkThemeChange = viewModel::setDarkTheme,
                            onResetPool = viewModel::resetPool,
                            onBack = { navController.popBackStack() },
                            onOpenAbout = { navController.navigate("about") }
                        )
                    }
                    composable("about") {
                        AboutScreen(onBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}
