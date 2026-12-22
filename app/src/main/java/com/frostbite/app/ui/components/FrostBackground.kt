package com.frostbite.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.frostbite.app.ui.theme.FrostbiteTheme

/**
 * Full-bleed obsidian-to-deep-ice backdrop with subtle silver-blue atmospheric depth.
 */
@Composable
fun FrostBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = FrostbiteTheme.colors

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawWithCache {
                val baseBrush = Brush.verticalGradient(
                    colors = listOf(colors.obsidian, colors.deepIce, colors.obsidian),
                )
                val topGlow = Brush.radialGradient(
                    colors = listOf(colors.ambientGlow, Color.Transparent),
                    center = Offset(size.width * 0.15f, size.height * 0.10f),
                    radius = (size.maxDimension * 0.55f).coerceAtLeast(1f),
                )
                val bottomGlow = Brush.radialGradient(
                    colors = listOf(colors.ambientGlow.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.88f),
                    radius = (size.maxDimension * 0.50f).coerceAtLeast(1f),
                )

                onDrawBehind {
                    drawRect(brush = baseBrush)
                    drawRect(brush = topGlow)
                    drawRect(brush = bottomGlow)
                }
            },
        content = content,
    )
}
