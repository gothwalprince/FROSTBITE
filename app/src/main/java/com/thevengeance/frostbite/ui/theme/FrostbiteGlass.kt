package com.thevengeance.frostbite.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.thevengeance.frostbite.ui.decorations.buildCornerDendrites
import com.thevengeance.frostbite.ui.decorations.drawCornerDendrites

/**
 * Tokens describing the physical beveled frozen-glass material properties.
 */
@Immutable
data class FrostbiteGlassTokens(
    val outerCatchlightWidth: Dp = 0.9.dp,
    val crystalRimBodyWidth: Dp = 3.2.dp,
    val innerEdgeShadowWidth: Dp = 2.0.dp,
    val elevation: Dp = 18.dp,
)

val FrostbiteGlass = FrostbiteGlassTokens()

val LocalFrostbiteGlass = staticCompositionLocalOf { FrostbiteGlass }

/**
 * Renders the reference-aligned thick beveled obsidian-crystal glass material:
 * 1. Ultra-dark obsidian interior with restrained corner frost haze
 * 2. Asymmetric polished diagonal light reflection (sharp specular edge + soft feather)
 * 3. Feathery ice-dendrite frost branches at top-left & bottom-right corners
 * 4. Continuous thick crystal bevel rim (outer catchlight, refracting icy body, soft inner depth)
 */
fun Modifier.frostGlassSurface(
    cornerRadius: Dp,
    colors: FrostbiteColorTokens,
    glass: FrostbiteGlassTokens = FrostbiteGlass,
    showCornerFrost: Boolean = true,
): Modifier = this.drawWithCache {
    val radiusPx = cornerRadius.toPx()
    val outerStrokePx = glass.outerCatchlightWidth.toPx()
    val rimBodyPx = glass.crystalRimBodyWidth.toPx()
    val innerShadowPx = glass.innerEdgeShadowWidth.toPx()

    val outerInset = outerStrokePx * 0.5f
    val rimBodyInset = outerStrokePx + rimBodyPx * 0.45f
    val innerShadowInset = outerStrokePx + rimBodyPx + innerShadowPx * 0.3f

    val clipPath = Path().apply {
        addRoundRect(
            RoundRect(
                rect = Rect(Offset.Zero, size),
                cornerRadius = CornerRadius(radiusPx, radiusPx),
            )
        )
    }

    // Ultra-dark obsidian core matching the reference's high-contrast interior
    val interiorBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xF206080D),
            Color(0xF5040609),
            Color(0xF2080C13),
        ),
        start = Offset.Zero,
        end = Offset(size.width, size.height),
    )

    // Asymmetric diagonal glass reflection: soft feather on one side, crisp specular edge on the other
    val diagonalReflectionBrush = Brush.linearGradient(
        0.00f to Color.Transparent,
        0.28f to Color.Transparent,
        0.41f to colors.iceBlue.copy(alpha = 0.025f),
        0.48f to colors.frostSilver.copy(alpha = 0.065f),
        0.515f to colors.crystalWhite.copy(alpha = 0.09f),
        0.53f to colors.iceBlue.copy(alpha = 0.015f),
        0.57f to Color.Transparent,
        1.00f to Color.Transparent,
        start = Offset(size.width * 0.10f, 0f),
        end = Offset(size.width * 0.90f, size.height),
    )

    // Soft atmospheric frost haze anchored at top-left and bottom-right corners
    val topLeftHaze = Brush.radialGradient(
        colors = listOf(
            colors.frostSilver.copy(alpha = 0.18f),
            colors.iceBlue.copy(alpha = 0.07f),
            Color.Transparent,
        ),
        center = Offset(size.width * 0.02f, size.height * 0.03f),
        radius = (size.minDimension * 0.44f).coerceAtLeast(1f),
    )

    val bottomRightHaze = Brush.radialGradient(
        colors = listOf(
            colors.iceBlue.copy(alpha = 0.15f),
            colors.frostSilver.copy(alpha = 0.05f),
            Color.Transparent,
        ),
        center = Offset(size.width * 0.98f, size.height * 0.97f),
        radius = (size.minDimension * 0.42f).coerceAtLeast(1f),
    )

    // Continuous thick crystal rim body (translucent icy glass refraction)
    val crystalRimBodyBrush = Brush.linearGradient(
        0.00f to colors.frostSilver.copy(alpha = 0.34f),
        0.24f to colors.iceBlue.copy(alpha = 0.18f),
        0.50f to colors.glassSurface.copy(alpha = 0.42f),
        0.78f to colors.iceBlue.copy(alpha = 0.16f),
        1.00f to colors.frostSilver.copy(alpha = 0.30f),
        start = Offset.Zero,
        end = Offset(size.width, size.height),
    )

    // Razor-sharp outer crystal catchlight
    val outerCatchlightBrush = Brush.linearGradient(
        0.00f to colors.crystalWhite.copy(alpha = 0.86f),
        0.20f to colors.iceBlue.copy(alpha = 0.45f),
        0.48f to colors.mutedIce.copy(alpha = 0.22f),
        0.76f to colors.iceBlue.copy(alpha = 0.38f),
        1.00f to colors.crystalWhite.copy(alpha = 0.72f),
        start = Offset.Zero,
        end = Offset(size.width, size.height),
    )

    // Soft inner recessed shadow separating the thick crystal rim from the dark interior
    val innerDepthShadow = Color(0x88020305)

    val dendrites = if (showCornerFrost) {
        buildCornerDendrites(size = size, colors = colors)
    } else {
        null
    }

    onDrawBehind {
        clipPath(clipPath) {
            drawRect(brush = interiorBrush)
            if (showCornerFrost) {
                drawRect(brush = topLeftHaze)
                drawRect(brush = bottomRightHaze)
            }
            drawRect(brush = diagonalReflectionBrush)

            if (dendrites != null) {
                drawCornerDendrites(dendrites = dendrites, colors = colors)
            }

            // Soft inner shadow transition
            drawRoundRect(
                color = innerDepthShadow,
                topLeft = Offset(innerShadowInset, innerShadowInset),
                size = Size(
                    (size.width - innerShadowInset * 2f).coerceAtLeast(0f),
                    (size.height - innerShadowInset * 2f).coerceAtLeast(0f),
                ),
                cornerRadius = CornerRadius(
                    (radiusPx - innerShadowInset).coerceAtLeast(0f),
                    (radiusPx - innerShadowInset).coerceAtLeast(0f),
                ),
                style = Stroke(width = innerShadowPx),
            )

            // Thick refracting crystal rim body
            drawRoundRect(
                brush = crystalRimBodyBrush,
                topLeft = Offset(rimBodyInset, rimBodyInset),
                size = Size(
                    (size.width - rimBodyInset * 2f).coerceAtLeast(0f),
                    (size.height - rimBodyInset * 2f).coerceAtLeast(0f),
                ),
                cornerRadius = CornerRadius(
                    (radiusPx - rimBodyInset).coerceAtLeast(0f),
                    (radiusPx - rimBodyInset).coerceAtLeast(0f),
                ),
                style = Stroke(width = rimBodyPx),
            )
        }

        // Crisp outer silver-white catchlight
        drawRoundRect(
            brush = outerCatchlightBrush,
            topLeft = Offset(outerInset, outerInset),
            size = Size(
                (size.width - outerInset * 2f).coerceAtLeast(0f),
                (size.height - outerInset * 2f).coerceAtLeast(0f),
            ),
            cornerRadius = CornerRadius(
                (radiusPx - outerInset).coerceAtLeast(0f),
                (radiusPx - outerInset).coerceAtLeast(0f),
            ),
            style = Stroke(width = outerStrokePx),
        )
    }
}
