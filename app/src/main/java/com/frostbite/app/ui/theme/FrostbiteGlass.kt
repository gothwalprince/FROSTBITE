package com.frostbite.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Tokens describing the frozen-glass material properties.
 */
@Immutable
data class FrostbiteGlassTokens(
    val borderWidth: Dp = 1.dp,
    val elevation: Dp = 12.dp,
)

val FrostbiteGlass = FrostbiteGlassTokens()

val LocalFrostbiteGlass = staticCompositionLocalOf { FrostbiteGlass }

/**
 * Renders a layered frozen-glass surface without per-frame blur:
 * translucent obsidian-ice fill, directional inner sheen, and icy specular border.
 */
fun Modifier.frostGlassSurface(
    cornerRadius: Dp,
    colors: FrostbiteColorTokens,
    borderWidth: Dp = 1.dp,
    showCornerFrost: Boolean = true,
): Modifier = this.drawWithCache {
    val radiusPx = cornerRadius.toPx()
    val strokePx = borderWidth.toPx()
    val cornerRadiusObj = CornerRadius(radiusPx, radiusPx)

    val fillBrush = Brush.linearGradient(
        colors = listOf(colors.glassFillTop, colors.glassFillBottom),
        start = Offset.Zero,
        end = Offset(size.width, size.height),
    )

    val innerReflectionBrush = Brush.radialGradient(
        colors = listOf(colors.innerReflection, Color.Transparent),
        center = Offset(size.width * 0.16f, size.height * 0.12f),
        radius = (size.maxDimension * 0.72f).coerceAtLeast(1f),
    )

    val borderBrush = Brush.linearGradient(
        colors = listOf(
            colors.borderHighlight,
            colors.borderMid,
            colors.borderShadow,
        ),
        start = Offset.Zero,
        end = Offset(size.width, size.height),
    )

    val topLeftFrostBrush = Brush.radialGradient(
        colors = listOf(colors.frostAccent, Color.Transparent),
        center = Offset.Zero,
        radius = (size.minDimension * 0.34f).coerceAtLeast(1f),
    )

    val bottomRightFrostBrush = Brush.radialGradient(
        colors = listOf(colors.frostAccent.copy(alpha = 0.22f), Color.Transparent),
        center = Offset(size.width, size.height),
        radius = (size.minDimension * 0.30f).coerceAtLeast(1f),
    )

    onDrawBehind {
        drawRoundRect(
            brush = fillBrush,
            cornerRadius = cornerRadiusObj,
        )
        drawRoundRect(
            brush = innerReflectionBrush,
            cornerRadius = cornerRadiusObj,
        )
        if (showCornerFrost) {
            drawRoundRect(
                brush = topLeftFrostBrush,
                cornerRadius = cornerRadiusObj,
            )
            drawRoundRect(
                brush = bottomRightFrostBrush,
                cornerRadius = cornerRadiusObj,
            )
        }
        drawRoundRect(
            brush = borderBrush,
            cornerRadius = cornerRadiusObj,
            style = Stroke(width = strokePx),
        )
    }
}
