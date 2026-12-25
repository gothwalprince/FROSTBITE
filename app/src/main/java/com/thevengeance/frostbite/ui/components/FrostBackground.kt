package com.thevengeance.frostbite.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme
import kotlin.math.cos
import kotlin.math.sin

/**
 * Full-bleed deep frozen obsidian environment with restrained icy reflections,
 * subtle peripheral frozen haze, and microscopic crystalline details.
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
                val baseObsidian = Brush.verticalGradient(
                    0.00f to Color(0xFF020305),
                    0.45f to colors.obsidian,
                    0.82f to Color(0xFF060A10),
                    1.00f to Color(0xFF020305),
                )

                val topLeftFrozenHaze = Brush.radialGradient(
                    colors = listOf(
                        colors.iceBlue.copy(alpha = 0.095f),
                        colors.deepIce.copy(alpha = 0.36f),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.04f, size.height * 0.04f),
                    radius = (size.maxDimension * 0.42f).coerceAtLeast(1f),
                )

                val bottomRightFrozenHaze = Brush.radialGradient(
                    colors = listOf(
                        colors.iceBlue.copy(alpha = 0.08f),
                        colors.deepIce.copy(alpha = 0.30f),
                        Color.Transparent,
                    ),
                    center = Offset(size.width * 0.96f, size.height * 0.95f),
                    radius = (size.maxDimension * 0.40f).coerceAtLeast(1f),
                )

                // Restrained asymmetric diagonal sheen across the dark obsidian backdrop
                val diagonalSheen = Brush.linearGradient(
                    0.00f to Color.Transparent,
                    0.40f to Color.Transparent,
                    0.49f to colors.frostSilver.copy(alpha = 0.025f),
                    0.515f to colors.crystalWhite.copy(alpha = 0.035f),
                    0.535f to Color.Transparent,
                    1.00f to Color.Transparent,
                    start = Offset(0f, size.height * 0.12f),
                    end = Offset(size.width, size.height * 0.88f),
                )

                // Peripheral microscopic crystalline needles (never in the center)
                val peripheralNeedles = Path().apply {
                    val seeds = listOf(
                        Triple(size.width * 0.06f, size.height * 0.12f, 26f),
                        Triple(size.width * 0.14f, size.height * 0.07f, 44f),
                        Triple(size.width * 0.04f, size.height * 0.23f, 18f),
                        Triple(size.width * 0.92f, size.height * 0.88f, 212f),
                        Triple(size.width * 0.85f, size.height * 0.93f, 196f),
                        Triple(size.width * 0.94f, size.height * 0.77f, 230f),
                    )
                    for ((sx, sy, deg) in seeds) {
                        val r1 = Math.toRadians(deg.toDouble()).toFloat()
                        val r2 = Math.toRadians((deg + 36f).toDouble()).toFloat()
                        moveTo(sx, sy)
                        lineTo(sx + cos(r1) * 18f, sy + sin(r1) * 18f)
                        moveTo(sx + cos(r1) * 7f, sy + sin(r1) * 7f)
                        lineTo(sx + cos(r2) * 13f, sy + sin(r2) * 13f)
                    }
                }

                // Restrained peripheral ice dust specks
                val ambientSpecks = listOf(
                    Offset(size.width * 0.10f, size.height * 0.17f) to 1.3f,
                    Offset(size.width * 0.22f, size.height * 0.10f) to 0.9f,
                    Offset(size.width * 0.07f, size.height * 0.29f) to 1.0f,
                    Offset(size.width * 0.17f, size.height * 0.24f) to 0.8f,
                    Offset(size.width * 0.82f, size.height * 0.16f) to 0.9f,
                    Offset(size.width * 0.89f, size.height * 0.75f) to 1.3f,
                    Offset(size.width * 0.77f, size.height * 0.85f) to 1.0f,
                    Offset(size.width * 0.93f, size.height * 0.63f) to 0.8f,
                    Offset(size.width * 0.15f, size.height * 0.84f) to 1.0f,
                    Offset(size.width * 0.81f, size.height * 0.91f) to 0.9f,
                )

                onDrawBehind {
                    drawRect(brush = baseObsidian)
                    drawRect(brush = topLeftFrozenHaze)
                    drawRect(brush = bottomRightFrozenHaze)
                    drawRect(brush = diagonalSheen)
                    drawPath(
                        path = peripheralNeedles,
                        color = colors.frostSilver.copy(alpha = 0.14f),
                        style = Stroke(width = 0.8f, cap = StrokeCap.Round),
                    )
                    for (i in ambientSpecks.indices) {
                        val (pos, r) = ambientSpecks[i]
                        drawCircle(
                            color = colors.frostSilver.copy(alpha = 0.22f),
                            radius = r,
                            center = pos,
                        )
                    }
                }
            },
        content = content,
    )
}
