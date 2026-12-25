package com.thevengeance.frostbite.ui.navigation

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
import com.thevengeance.frostbite.ui.MainViewModel
import com.thevengeance.frostbite.ui.animations.rememberSnowfallState
import com.thevengeance.frostbite.ui.components.FrostBackground
import com.thevengeance.frostbite.ui.components.FrostDestination
import com.thevengeance.frostbite.ui.components.FrostNavigationBar
import com.thevengeance.frostbite.ui.home.HomeRoute
import com.thevengeance.frostbite.ui.icons.IconsRoute
import com.thevengeance.frostbite.ui.settings.SettingsRoute
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme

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
