package com.frostbite.app.ui.home

import com.frostbite.app.data.FrostIconItem
import com.frostbite.app.iconpack.LauncherCompatibilityInfo

/**
 * Immutable UI state for the FROSTBITE Home screen.
 */
data class HomeUiState(
    val title: String = "FROSTBITE",
    val subtitle: String = "Same winter. Same glass. Different frozen identities.",
    val previewIcons: List<FrostIconItem> = emptyList(),
    val supportedIconCount: Int = 0,
    val installedLaunchers: List<LauncherCompatibilityInfo> = emptyList(),
)
