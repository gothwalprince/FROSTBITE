package com.frostbite.app.ui.components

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
import com.frostbite.app.ui.theme.FrostbiteTheme
import com.frostbite.app.ui.theme.frostGlassSurface

/**
 * Reusable frozen-glass container with obsidian translucency, inner reflection,
 * directional icy border, and restrained corner frost accents.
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
                spotColor = colors.obsidian,
            )
            .clip(shape)
            .frostGlassSurface(
                cornerRadius = cornerRadius,
                colors = colors,
                borderWidth = glass.borderWidth,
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
