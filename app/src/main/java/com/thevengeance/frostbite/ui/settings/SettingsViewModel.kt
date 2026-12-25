package com.thevengeance.frostbite.ui.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import com.thevengeance.frostbite.BuildConfig
import com.thevengeance.frostbite.data.FrostIconCatalog
import com.thevengeance.frostbite.iconpack.LauncherCompatibility
import com.thevengeance.frostbite.iconpack.LauncherCompatibilityInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SettingsUiState(
    val appName: String = "FROSTBITE",
    val versionName: String = BuildConfig.VERSION_NAME,
    val versionCode: Int = BuildConfig.VERSION_CODE,
    val applicationId: String = BuildConfig.APPLICATION_ID,
    val iconCount: Int = FrostIconCatalog.icons.size,
    val launchers: List<LauncherCompatibilityInfo> = emptyList(),
)

class SettingsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun loadLaunchers(context: Context) {
        val list = LauncherCompatibility.inspectLaunchers(context)
        _uiState.update { it.copy(launchers = list) }
    }
}
