package com.frostbite.app.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.frostbite.app.ui.MainViewModel
import com.frostbite.app.ui.animations.rememberSnowfallState
import com.frostbite.app.ui.components.FrostBackground
import com.frostbite.app.ui.components.FrostDestination
import com.frostbite.app.ui.components.FrostNavigationBar
import com.frostbite.app.ui.home.HomeRoute
import com.frostbite.app.ui.icons.IconsRoute
import com.frostbite.app.ui.settings.SettingsRoute
import com.frostbite.app.ui.theme.FrostbiteTheme

/**
 * Root three-tab shell (Home | Icons | Settings) using SaveableStateHolder
 * and hoisting SnowfallState so accumulated snow persists across tab switches.
 */
@Composable
fun FrostAppShell(
    mainViewModel: MainViewModel = viewModel(),
) {
    val mainState by mainViewModel.uiState.collectAsStateWithLifecycle()

    FrostbiteTheme(
        userReducedMotionOverride = mainState.userReducedMotionOverride,
    ) {
        val isReducedMotion = FrostbiteTheme.isReducedMotion
        val snowfallState = rememberSnowfallState(isReducedMotion = isReducedMotion)
        val saveableStateHolder = rememberSaveableStateHolder()

        BackHandler(enabled = mainState.currentDestination != FrostDestination.HOME) {
            mainViewModel.selectDestination(FrostDestination.HOME)
        }

        FrostBackground {
            Box(modifier = Modifier.fillMaxSize()) {
                saveableStateHolder.SaveableStateProvider(key = mainState.currentDestination.name) {
                    when (mainState.currentDestination) {
                        FrostDestination.HOME -> HomeRoute(
                            shouldPlayColdReveal = mainState.shouldPlayColdReveal,
                            onColdRevealFinished = mainViewModel::markColdRevealFinished,
                            onOpenIcons = { mainViewModel.selectDestination(FrostDestination.ICONS) },
                        )
                        FrostDestination.ICONS -> IconsRoute()
                        FrostDestination.SETTINGS -> SettingsRoute(
                            userReducedMotionOverride = mainState.userReducedMotionOverride,
                            onSetReducedMotionOverride = mainViewModel::setReducedMotionOverride,
                        )
                    }
                }

                FrostNavigationBar(
                    currentDestination = mainState.currentDestination,
                    snowfallState = snowfallState,
                    onSelect = mainViewModel::selectDestination,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
            }
        }
    }
}
