package com.thevengeance.frostbite.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import com.thevengeance.frostbite.data.FrostIconCatalog
import com.thevengeance.frostbite.iconpack.LauncherCompatibility
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for the FROSTBITE Home screen following unidirectional data flow.
 */
class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        HomeUiState(
            previewIcons = FrostIconCatalog.icons,
            supportedIconCount = FrostIconCatalog.icons.size,
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun refreshLaunchers(context: Context) {
        val launchers = LauncherCompatibility.inspectLaunchers(context)
        _uiState.update { it.copy(installedLaunchers = launchers) }
    }
}
