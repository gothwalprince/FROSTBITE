package com.thevengeance.frostbite.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme
import com.thevengeance.frostbite.ui.theme.frostGlassSurface

/**
 * Reusable frozen-glass container matching the FROSTBITE master visual reference:
 * deep obsidian interior, multi-layered beveled icy rim, diagonal glass reflection,
 * and restrained crystalline edge treatment with an unobstructed content core.
 */
@Composable
fun FrostGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = FrostbiteTheme.shapes.cardCornerRadius,
    contentPadding: Dp = FrostbiteTheme.spacing.cardPadding,
    showCornerFrost: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = FrostbiteTheme.colors
    val glass = FrostbiteTheme.glass
    val shape = FrostbiteTheme.shapes.card

    Box(
        modifier = modifier
            .shadow(
                elevation = glass.elevation,
                shape = shape,
                ambientColor = colors.obsidian,
                spotColor = colors.iceBlue.copy(alpha = 0.22f),
            )
            .clip(shape)
            .frostGlassSurface(
                cornerRadius = cornerRadius,
                colors = colors,
                glass = glass,
                showCornerFrost = showCornerFrost,
            )
            .padding(contentPadding),
        content = content,
    )
}

@Preview(showBackground = true)
@Composable
private fun FrostGlassCardPreview() {
    FrostbiteTheme {
        FrostBackground {
            FrostGlassCard(
                modifier = Modifier.padding(FrostbiteTheme.spacing.lg),
            ) {
                Text(
                    text = "FROSTBITE",
                    color = FrostbiteTheme.colors.crystalWhite,
                )
            }
        }
    }
}
