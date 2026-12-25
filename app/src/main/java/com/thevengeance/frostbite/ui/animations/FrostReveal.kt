package com.thevengeance.frostbite.ui.animations

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme

/**
 * Typography-based frost-mask reveal for the FROSTBITE wordmark on cold launches.
 * Plays once per process cold launch and respects reduced-motion preferences.
 */
@Composable
fun FrostRevealWordmark(
    text: String,
    style: TextStyle,
    shouldAnimate: Boolean,
    onRevealFinished: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val motion = FrostbiteTheme.motion
    val isReducedMotion = FrostbiteTheme.isReducedMotion

    val progress = remember(shouldAnimate, isReducedMotion) {
        Animatable(if (!shouldAnimate || isReducedMotion) 1f else 0f)
    }

    LaunchedEffect(shouldAnimate, isReducedMotion) {
        if (shouldAnimate && !isReducedMotion && progress.value < 1f) {
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = motion.revealDurationMs,
                    easing = motion.standardEasing,
                ),
            )
            onRevealFinished()
        } else if (shouldAnimate) {
            onRevealFinished()
        }
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                compositingStrategy = CompositingStrategy.Offscreen
            }
            .drawWithContent {
                drawContent()
                val p = progress.value
                if (p < 1f) {
                    val edgeX = size.width * (p * 1.25f)
                    val shimmerWidth = (size.width * 0.16f).coerceAtLeast(1f)
                    // Subtle icy highlight along the reveal front before alpha masking
                    drawRect(
                        brush = Brush.linearGradient(
                            0.00f to Color.Transparent,
                            0.45f to colors.iceBlue.copy(alpha = 0.25f),
                            0.55f to colors.crystalWhite.copy(alpha = 0.35f),
                            1.00f to Color.Transparent,
                            start = Offset(edgeX - shimmerWidth, 0f),
                            end = Offset(edgeX, 0f),
                        ),
                        blendMode = BlendMode.SrcAtop,
                    )
                    // Frost-mask reveal (DstIn preserves destination alpha where mask is opaque)
                    drawRect(
                        brush = Brush.linearGradient(
                            0.00f to Color.Black,
                            0.82f to Color.Black,
                            1.00f to Color.Transparent,
                            start = Offset.Zero,
                            end = Offset(edgeX.coerceAtLeast(1f), 0f),
                        ),
                        blendMode = BlendMode.DstIn,
                    )
                }
            },
    ) {
        Text(
            text = text,
            style = style,
            color = colors.crystalWhite,
        )
    }
}
