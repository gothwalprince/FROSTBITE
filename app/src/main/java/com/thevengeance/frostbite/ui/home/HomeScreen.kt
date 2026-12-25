package com.thevengeance.frostbite.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thevengeance.frostbite.iconpack.LauncherApplyOutcome
import com.thevengeance.frostbite.iconpack.LauncherCompatibility
import com.thevengeance.frostbite.ui.animations.FrostRevealWordmark
import com.thevengeance.frostbite.ui.components.FrostButton
import com.thevengeance.frostbite.ui.components.FrostGlassCard
import com.thevengeance.frostbite.ui.components.FrostIconTile
import com.thevengeance.frostbite.ui.components.FrostSectionHeader
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme

@Composable
fun HomeRoute(
    shouldPlayColdReveal: Boolean,
    onColdRevealFinished: () -> Unit,
    onOpenIcons: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(),
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.refreshLaunchers(context)
    }

    HomeScreen(
        uiState = uiState,
        shouldPlayColdReveal = shouldPlayColdReveal,
        onColdRevealFinished = onColdRevealFinished,
        onOpenIcons = onOpenIcons,
        modifier = modifier,
    )
}

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    shouldPlayColdReveal: Boolean,
    onColdRevealFinished: () -> Unit,
    onOpenIcons: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = FrostbiteTheme.colors
    val spacing = FrostbiteTheme.spacing
    var applyOutcome by remember { mutableStateOf<LauncherApplyOutcome?>(null) }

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
        // Hero FROSTBITE Branding Card
        item {
            FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "WINTER GLASS ICON PACK",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.iceBlue,
                    )
                    Spacer(modifier = Modifier.height(spacing.xs))
                    FrostRevealWordmark(
                        text = uiState.title,
                        style = MaterialTheme.typography.displaySmall,
                        shouldAnimate = shouldPlayColdReveal,
                        onRevealFinished = onColdRevealFinished,
                    )
                    Spacer(modifier = Modifier.height(spacing.xs))
                    Text(
                        text = uiState.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.mutedIce,
                    )
                }
            }
        }

        // Collection Stats & Supported Launchers Summary
        item {
            val installedCompatibleCount = uiState.installedLaunchers.count { it.isInstalled }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            ) {
                FrostGlassCard(
                    modifier = Modifier.weight(1f),
                    showCornerFrost = false,
                ) {
                    Column {
                        Text(
                            text = "ICONS",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.iceBlue,
                        )
                        Spacer(modifier = Modifier.height(spacing.xs))
                        Text(
                            text = "${uiState.supportedIconCount}",
                            style = MaterialTheme.typography.displaySmall,
                            color = colors.crystalWhite,
                        )
                        Text(
                            text = "Approved artworks",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.mutedIce,
                        )
                    }
                }

                FrostGlassCard(
                    modifier = Modifier.weight(1f),
                    showCornerFrost = false,
                ) {
                    Column {
                        Text(
                            text = "LAUNCHERS",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.iceBlue,
                        )
                        Spacer(modifier = Modifier.height(spacing.xs))
                        Text(
                            text = "$installedCompatibleCount",
                            style = MaterialTheme.typography.displaySmall,
                            color = colors.crystalWhite,
                        )
                        Text(
                            text = "Detected on device",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.mutedIce,
                        )
                    }
                }
            }
        }

        // Six-Icon Collection Preview
        item {
            FrostSectionHeader(
                title = "Approved Collection",
                subtitle = "${uiState.supportedIconCount} FROSTBITE obsidian-glass icons",
            )
            Spacer(modifier = Modifier.height(spacing.sm))
            FrostGlassCard(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = 12.dp,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(spacing.sm),
                        contentPadding = PaddingValues(horizontal = 4.dp),
                    ) {
                        items(uiState.previewIcons, key = { it.id }) { icon ->
                            FrostIconTile(
                                item = icon,
                                onClick = onOpenIcons,
                                modifier = Modifier.width(84.dp),
                            )
                        }
                    }
                    FrostButton(
                        label = "Browse All ${uiState.supportedIconCount} Icons",
                        onClick = onOpenIcons,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }

        // ColorOS 17 & Launcher Application Flow
        item {
            FrostSectionHeader(
                title = "Apply Icons",
                subtitle = "ColorOS 17 & compatible Android launchers",
            )
            Spacer(modifier = Modifier.height(spacing.sm))
            FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    Text(
                        text = "On ColorOS 17 / OxygenOS, open Wallpaper & style → Icons → Custom and select FROSTBITE. Disable 'Match wallpaper colors' if system dark circular icons override custom packs.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.frostSilver,
                    )
                    applyOutcome?.let { outcome ->
                        val (heading, body) = when (outcome) {
                            is LauncherApplyOutcome.OpenedPicker ->
                                "Launcher Picker Opened (${outcome.launcherName})" to outcome.message
                            is LauncherApplyOutcome.ManualRequired ->
                                "Manual Step Required (${outcome.launcherName})" to outcome.instructions
                            is LauncherApplyOutcome.Unsupported ->
                                "Launcher Not Supported" to outcome.reason
                        }
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.labelLarge,
                                color = colors.iceBlue,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.crystalWhite,
                            )
                        }
                    }
                    FrostButton(
                        label = "Apply FROSTBITE Icons",
                        onClick = { applyOutcome = LauncherCompatibility.applyToLauncher(context) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
