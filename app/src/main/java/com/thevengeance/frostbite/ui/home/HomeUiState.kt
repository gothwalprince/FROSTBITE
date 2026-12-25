package com.thevengeance.frostbite.ui.home

import com.thevengeance.frostbite.data.FrostIconItem
import com.thevengeance.frostbite.iconpack.LauncherCompatibilityInfo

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
