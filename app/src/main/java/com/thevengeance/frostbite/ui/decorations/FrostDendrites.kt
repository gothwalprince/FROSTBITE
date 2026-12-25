package com.thevengeance.frostbite.ui.decorations

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.thevengeance.frostbite.ui.theme.FrostbiteColorTokens
import kotlin.math.cos
import kotlin.math.sin

/**
 * Pre-computed feathery ice-dendrite geometry for a glass surface's
 * top-left and bottom-right corners. Built once inside drawWithCache.
 */
class CachedCornerDendrites(
    val primaryPath: Path,
    val secondaryPath: Path,
    val fineNeedlesPath: Path,
    val topLeftBrush: Brush,
    val bottomRightBrush: Brush,
    val iceDust: List<Pair<Offset, Float>>,
)

/**
 * Builds natural fractal-like ice-fern dendrite paths anchored strictly at
 * top-left and bottom-right corners, leaving the central content area clear.
 */
fun buildCornerDendrites(
    size: Size,
    colors: FrostbiteColorTokens,
): CachedCornerDendrites {
    val primaryPath = Path()
    val secondaryPath = Path()
    val fineNeedlesPath = Path()

    val minDim = size.minDimension.coerceAtLeast(1f)
    val baseReach = (minDim * 0.28f).coerceIn(36f, 155f)

    if (minDim > 40f) {
        // Top-left primary dendrite cluster
        appendDendriteFern(
            origin = Offset(2f, 2f),
            angleDeg = 32f,
            length = baseReach * 1.05f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = 1f,
        )
        appendDendriteFern(
            origin = Offset(10f, 1f),
            angleDeg = 14f,
            length = baseReach * 0.85f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = 1f,
        )
        appendDendriteFern(
            origin = Offset(1f, 14f),
            angleDeg = 56f,
            length = baseReach * 0.78f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = -1f,
        )
        // Small creeping frost sprig along left edge
        appendDendriteFern(
            origin = Offset(1f, size.height * 0.24f),
            angleDeg = 22f,
            length = baseReach * 0.36f,
            primaryPath = secondaryPath,
            secondaryPath = fineNeedlesPath,
            finePath = fineNeedlesPath,
            sideSign = 1f,
        )

        // Bottom-right primary dendrite cluster (asymmetric mirror)
        val brOrigin = Offset(size.width - 2f, size.height - 2f)
        appendDendriteFern(
            origin = brOrigin,
            angleDeg = 214f,
            length = baseReach * 1.02f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = 1f,
        )
        appendDendriteFern(
            origin = Offset(size.width - 12f, size.height - 1f),
            angleDeg = 194f,
            length = baseReach * 0.82f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = 1f,
        )
        appendDendriteFern(
            origin = Offset(size.width - 1f, size.height - 16f),
            angleDeg = 238f,
            length = baseReach * 0.75f,
            primaryPath = primaryPath,
            secondaryPath = secondaryPath,
            finePath = fineNeedlesPath,
            sideSign = -1f,
        )
        // Small creeping frost sprig along right edge
        appendDendriteFern(
            origin = Offset(size.width - 1f, size.height * 0.72f),
            angleDeg = 202f,
            length = baseReach * 0.34f,
            primaryPath = secondaryPath,
            secondaryPath = fineNeedlesPath,
            finePath = fineNeedlesPath,
            sideSign = -1f,
        )
    }

    val topLeftBrush = Brush.radialGradient(
        0.00f to colors.crystalWhite.copy(alpha = 0.88f),
        0.35f to colors.frostSilver.copy(alpha = 0.65f),
        0.70f to colors.iceBlue.copy(alpha = 0.32f),
        1.00f to Color.Transparent,
        center = Offset.Zero,
        radius = (baseReach * 1.25f).coerceAtLeast(1f),
    )

    val bottomRightBrush = Brush.radialGradient(
        0.00f to colors.crystalWhite.copy(alpha = 0.82f),
        0.35f to colors.frostSilver.copy(alpha = 0.58f),
        0.70f to colors.iceBlue.copy(alpha = 0.28f),
        1.00f to Color.Transparent,
        center = Offset(size.width, size.height),
        radius = (baseReach * 1.22f).coerceAtLeast(1f),
    )

    val iceDust = listOf(
        Offset(size.width * 0.08f, size.height * 0.22f) to 1.2f,
        Offset(size.width * 0.14f, size.height * 0.14f) to 0.9f,
        Offset(size.width * 0.21f, size.height * 0.08f) to 1.0f,
        Offset(size.width * 0.05f, size.height * 0.34f) to 0.8f,
        Offset(size.width * 0.91f, size.height * 0.77f) to 1.2f,
        Offset(size.width * 0.85f, size.height * 0.86f) to 0.9f,
        Offset(size.width * 0.78f, size.height * 0.91f) to 1.0f,
        Offset(size.width * 0.94f, size.height * 0.66f) to 0.8f,
    )

    return CachedCornerDendrites(
        primaryPath = primaryPath,
        secondaryPath = secondaryPath,
        fineNeedlesPath = fineNeedlesPath,
        topLeftBrush = topLeftBrush,
        bottomRightBrush = bottomRightBrush,
        iceDust = iceDust,
    )
}

/**
 * Draws cached corner dendrite frost layers cleanly inside a clipped glass DrawScope.
 */
fun DrawScope.drawCornerDendrites(
    dendrites: CachedCornerDendrites,
    colors: FrostbiteColorTokens,
) {
    drawPath(
        path = dendrites.primaryPath,
        brush = dendrites.topLeftBrush,
        style = Stroke(width = 1.6f, cap = StrokeCap.Round),
    )
    drawPath(
        path = dendrites.primaryPath,
        brush = dendrites.bottomRightBrush,
        style = Stroke(width = 1.6f, cap = StrokeCap.Round),
    )
    drawPath(
        path = dendrites.secondaryPath,
        brush = dendrites.topLeftBrush,
        style = Stroke(width = 1.0f, cap = StrokeCap.Round),
    )
    drawPath(
        path = dendrites.secondaryPath,
        brush = dendrites.bottomRightBrush,
        style = Stroke(width = 1.0f, cap = StrokeCap.Round),
    )
    drawPath(
        path = dendrites.fineNeedlesPath,
        color = colors.frostSilver.copy(alpha = 0.24f),
        style = Stroke(width = 0.65f, cap = StrokeCap.Round),
    )
    for (i in dendrites.iceDust.indices) {
        val (pos, r) = dendrites.iceDust[i]
        drawCircle(
            color = colors.crystalWhite.copy(alpha = 0.34f),
            radius = r,
            center = pos,
        )
    }
}

private fun appendDendriteFern(
    origin: Offset,
    angleDeg: Float,
    length: Float,
    primaryPath: Path,
    secondaryPath: Path,
    finePath: Path,
    sideSign: Float,
) {
    val rad = Math.toRadians(angleDeg.toDouble()).toFloat()
    val dx = cos(rad)
    val dy = sin(rad)
    val end = Offset(origin.x + dx * length, origin.y + dy * length)

    primaryPath.moveTo(origin.x, origin.y)
    primaryPath.lineTo(end.x, end.y)

    // Primary side branches stepping outward along the main spine
    val branchCount = 7
    for (i in 1..branchCount) {
        val t = i / (branchCount + 0.8f)
        val anchor = Offset(origin.x + dx * length * t, origin.y + dy * length * t)
        val taper = (1f - t * 0.72f) * (length * 0.42f)

        for (dir in listOf(-1f, 1f)) {
            val branchAngle = angleDeg + dir * (38f + (i % 2) * 8f) * sideSign
            val bRad = Math.toRadians(branchAngle.toDouble()).toFloat()
            val bDx = cos(bRad)
            val bDy = sin(bRad)
            val bEnd = Offset(anchor.x + bDx * taper, anchor.y + bDy * taper)

            secondaryPath.moveTo(anchor.x, anchor.y)
            secondaryPath.lineTo(bEnd.x, bEnd.y)

            // Fine feathery sub-needles on each side branch
            val subCount = 3
            for (j in 1..subCount) {
                val st = j / (subCount + 0.5f)
                val sAnchor = Offset(anchor.x + bDx * taper * st, anchor.y + bDy * taper * st)
                val sLen = taper * (0.45f - st * 0.25f)
                for (sDir in listOf(-1f, 1f)) {
                    val sRad = Math.toRadians((branchAngle + sDir * 40f).toDouble()).toFloat()
                    finePath.moveTo(sAnchor.x, sAnchor.y)
                    finePath.lineTo(
                        sAnchor.x + cos(sRad) * sLen,
                        sAnchor.y + sin(sRad) * sLen,
                    )
                }
            }
        }
    }
}
