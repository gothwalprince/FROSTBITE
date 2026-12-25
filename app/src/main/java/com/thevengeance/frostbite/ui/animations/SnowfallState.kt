package com.thevengeance.frostbite.ui.animations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.thevengeance.frostbite.ui.theme.FrostbiteColorTokens
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

private class SnowParticle(
    var xNorm: Float,
    var yDp: Float,
    var speedDpPerSec: Float,
    var driftAmpDp: Float,
    var phase: Float,
    var radiusDp: Float,
    var alpha: Float,
)

/**
 * Pre-allocated snowfall & upper-edge accumulation state for FrostNavigationBar.
 * Hoisted above tab switching so accumulated snow persists across tabs and resets
 * only on process restart.
 */
@Stable
class SnowfallState(
    particleCount: Int = 30,
    private val binCount: Int = 56,
    val airspaceHeightDp: Float = 28f,
    private val maxSnowHeightDp: Float = 4.2f,
) {
    private val rng = Random(20261222)
    private val particles: Array<SnowParticle>
    private val snowHeightDp = FloatArray(binCount)
    private val ridgePath = Path()
    private var elapsedSec = 0f

    /**
     * Read strictly inside Canvas onDraw so only the snowfall overlay invalidates.
     */
    var frameTick by mutableLongStateOf(0L)
        private set

    init {
        for (i in 0 until binCount) {
            val wave = sin(i * 0.45f) * 0.25f + sin(i * 1.15f) * 0.15f
            snowHeightDp[i] = (0.95f + wave).coerceIn(0.55f, 1.5f)
        }
        particles = Array(particleCount) { idx ->
            createParticle(initialY = (idx.toFloat() / particleCount) * airspaceHeightDp)
        }
    }

    private fun createParticle(initialY: Float): SnowParticle {
        return SnowParticle(
            xNorm = rng.nextFloat(),
            yDp = initialY,
            speedDpPerSec = 9f + rng.nextFloat() * 11f,
            driftAmpDp = 1.5f + rng.nextFloat() * 2.5f,
            phase = rng.nextFloat() * (2f * PI.toFloat()),
            radiusDp = 0.85f + rng.nextFloat() * 1.15f,
            alpha = 0.42f + rng.nextFloat() * 0.43f,
        )
    }

    fun step(dtSec: Float) {
        val dt = dtSec.coerceIn(0f, 0.05f)
        elapsedSec += dt

        // Gentle compaction so the ridge plateaus naturally over long sessions
        val decay = 0.032f * dt
        for (i in 0 until binCount) {
            if (snowHeightDp[i] > 0.75f) {
                snowHeightDp[i] = (snowHeightDp[i] - decay).coerceAtLeast(0.75f)
            }
        }

        for (i in particles.indices) {
            val p = particles[i]
            p.yDp += p.speedDpPerSec * dt

            val bin = (p.xNorm * (binCount - 1)).toInt().coerceIn(0, binCount - 1)
            val targetY = airspaceHeightDp - snowHeightDp[bin]

            if (p.yDp >= targetY) {
                // Smooth [0.25, 0.50, 0.25] snow deposit along upper bar edge
                val deposit = 0.14f * p.radiusDp
                snowHeightDp[bin] = (snowHeightDp[bin] + deposit * 0.50f).coerceAtMost(maxSnowHeightDp)
                if (bin > 0) {
                    snowHeightDp[bin - 1] = (snowHeightDp[bin - 1] + deposit * 0.25f).coerceAtMost(maxSnowHeightDp)
                }
                if (bin < binCount - 1) {
                    snowHeightDp[bin + 1] = (snowHeightDp[bin + 1] + deposit * 0.25f).coerceAtMost(maxSnowHeightDp)
                }

                // Recycle particle to top of airspace
                p.yDp = -rng.nextFloat() * 4f
                p.xNorm = rng.nextFloat()
                p.speedDpPerSec = 9f + rng.nextFloat() * 11f
                p.phase = rng.nextFloat() * (2f * PI.toFloat())
            }
        }

        frameTick++
    }

    fun draw(
        scope: DrawScope,
        barTopY: Float,
        colors: FrostbiteColorTokens,
        showFallingParticles: Boolean,
    ) = with(scope) {
        // Read frameTick inside DrawScope only
        @Suppress("UNUSED_VARIABLE")
        val tick = frameTick

        val w = size.width
        if (w <= 0f) return

        // 1. Draw smooth accumulated snow ridge along the upper border of the navigation bar
        ridgePath.reset()
        val stepX = w / (binCount - 1).coerceAtLeast(1)
        ridgePath.moveTo(0f, barTopY + 1.5f)
        ridgePath.lineTo(0f, barTopY - snowHeightDp[0].dp.toPx())

        for (i in 0 until binCount - 1) {
            val x0 = i * stepX
            val y0 = barTopY - snowHeightDp[i].dp.toPx()
            val x1 = (i + 1) * stepX
            val y1 = barTopY - snowHeightDp[i + 1].dp.toPx()
            val midX = (x0 + x1) * 0.5f
            val midY = (y0 + y1) * 0.5f
            ridgePath.quadraticTo(x0, y0, midX, midY)
        }
        ridgePath.lineTo(w, barTopY - snowHeightDp[binCount - 1].dp.toPx())
        ridgePath.lineTo(w, barTopY + 1.5f)
        ridgePath.close()

        drawPath(
            path = ridgePath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    colors.crystalWhite.copy(alpha = 0.78f),
                    colors.iceBlue.copy(alpha = 0.45f),
                    Color.Transparent,
                ),
                startY = barTopY - maxSnowHeightDp.dp.toPx(),
                endY = barTopY + 2f,
            ),
        )

        // Fine crystalline glints embedded along the accumulated snow ridge
        for (i in 2 until binCount - 2 step 5) {
            val gx = i * stepX
            val gy = barTopY - snowHeightDp[i].dp.toPx() * 0.65f
            drawCircle(
                color = colors.crystalWhite.copy(alpha = 0.55f),
                radius = 0.9.dp.toPx(),
                center = Offset(gx, gy),
            )
        }

        // 2. Draw falling snow particles in the airspace immediately above the bar
        if (showFallingParticles) {
            val airspacePx = airspaceHeightDp.dp.toPx()
            for (i in particles.indices) {
                val p = particles[i]
                val py = (barTopY - airspacePx) + p.yDp.dp.toPx()
                if (py < barTopY - airspacePx || py > barTopY) continue

                val driftPx = (sin(elapsedSec * 1.4f + p.phase) * p.driftAmpDp).dp.toPx()
                val px = (p.xNorm * w + driftPx).coerceIn(2f, w - 2f)
                val fadeIn = ((p.yDp / 6f).coerceIn(0f, 1f))
                drawCircle(
                    color = colors.frostSilver.copy(alpha = p.alpha * fadeIn),
                    radius = p.radiusDp.dp.toPx(),
                    center = Offset(px, py),
                )
            }
        }
    }
}

@Composable
fun rememberSnowfallState(isReducedMotion: Boolean): SnowfallState {
    val state = remember { SnowfallState() }
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner, isReducedMotion) {
        if (isReducedMotion) return@LaunchedEffect
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            var lastNanos = 0L
            while (true) {
                withFrameNanos { nanos ->
                    if (lastNanos != 0L) {
                        val dtSec = (nanos - lastNanos) / 1_000_000_000f
                        state.step(dtSec)
                    }
                    lastNanos = nanos
                }
            }
        }
    }

    return state
}
