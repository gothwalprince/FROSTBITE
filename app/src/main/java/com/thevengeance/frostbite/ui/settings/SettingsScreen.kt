package com.thevengeance.frostbite.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thevengeance.frostbite.ui.components.FrostButton
import com.thevengeance.frostbite.ui.components.FrostGlassCard
import com.thevengeance.frostbite.ui.components.FrostSectionHeader
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme

@Composable
fun SettingsRoute(
    userReducedMotionOverride: Boolean?,
    onSetReducedMotionOverride: (Boolean?) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel(),
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadLaunchers(context)
    }

    SettingsScreen(
        uiState = uiState,
        userReducedMotionOverride = userReducedMotionOverride,
        onSetReducedMotionOverride = onSetReducedMotionOverride,
        modifier = modifier,
    )
}

@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    userReducedMotionOverride: Boolean?,
    onSetReducedMotionOverride: (Boolean?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val spacing = FrostbiteTheme.spacing
    val isReducedMotion = FrostbiteTheme.isReducedMotion

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(
            start = spacing.screenHorizontal,
            end = spacing.screenHorizontal,
            top = spacing.md,
            bottom = 136.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(spacing.md),
    ) {
        item {
            FrostSectionHeader(
                title = "Settings",
                subtitle = "FROSTBITE pack info & launcher compatibility",
            )
        }

        item {
            FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    Text(
                        text = uiState.appName,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.crystalWhite,
                    )
                    Text(
                        text = "Version ${uiState.versionName} (${uiState.versionCode})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.frostSilver,
                    )
                    Text(
                        text = "Package: ${uiState.applicationId}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.mutedIce,
                    )
                    Text(
                        text = "Approved Icons: ${uiState.iconCount} • Free, no ads or purchases",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.iceBlue,
                    )
                }
            }
        }

        item {
            FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Reduced Motion",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.crystalWhite,
                            )
                            val modeLabel = when (userReducedMotionOverride) {
                                true -> "Forced On (static snow)"
                                false -> "Forced Off"
                                null -> if (isReducedMotion) "System (Reduced)" else "System (Standard)"
                            }
                            Text(
                                text = modeLabel,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.mutedIce,
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                    ) {
                        FrostButton(
                            label = "System",
                            onClick = { onSetReducedMotionOverride(null) },
                            modifier = Modifier.weight(1f),
                        )
                        FrostButton(
                            label = if (userReducedMotionOverride == true) "Active" else "Reduce",
                            onClick = {
                                val next = if (userReducedMotionOverride == true) null else true
                                onSetReducedMotionOverride(next)
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        item {
            FrostSectionHeader(
                title = "Launcher Compatibility",
                subtitle = "appfilter.xml & drawable-nodpi integration",
            )
            Spacer(modifier = Modifier.height(spacing.sm))
            FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    val installed = uiState.launchers.filter { it.isInstalled }
                    val displayList = installed.ifEmpty { uiState.launchers.take(4) }
                    displayList.forEach { entry ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            val statusTag = if (entry.isInstalled) "Installed" else "Not installed"
                            Text(
                                text = "${entry.name} ($statusTag)",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.crystalWhite,
                            )
                            Text(
                                text = entry.supportLevel.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.iceBlue,
                            )
                            Text(
                                text = entry.notes,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.mutedIce,
                            )
                        }
                    }
                }
            }
        }
    }
}
