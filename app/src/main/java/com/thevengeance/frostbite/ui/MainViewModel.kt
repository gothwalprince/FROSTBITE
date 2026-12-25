package com.thevengeance.frostbite.ui

import androidx.lifecycle.ViewModel
import com.thevengeance.frostbite.ui.components.FrostDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MainUiState(
    val currentDestination: FrostDestination = FrostDestination.HOME,
    val shouldPlayColdReveal: Boolean = true,
    val userReducedMotionOverride: Boolean? = null,
)

/**
 * Root ViewModel preserving cold-launch reveal state across configuration changes
 * and resetting naturally when the application process restarts.
 */
class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun selectDestination(destination: FrostDestination) {
        _uiState.update { it.copy(currentDestination = destination) }
    }

    fun markColdRevealFinished() {
        _uiState.update {
            if (it.shouldPlayColdReveal) it.copy(shouldPlayColdReveal = false) else it
        }
    }

    fun setReducedMotionOverride(enabled: Boolean?) {
        _uiState.update { it.copy(userReducedMotionOverride = enabled) }
    }
}
