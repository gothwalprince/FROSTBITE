package com.thevengeance.frostbite.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.thevengeance.frostbite.ui.animations.SnowfallState
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme
import com.thevengeance.frostbite.ui.theme.frostGlassSurface

enum class FrostDestination(val label: String) {
    HOME("Home"),
    ICONS("Icons"),
    SETTINGS("Settings"),
}

/**
 * Custom FROSTBITE frozen-glass bottom navigation bar with live upper-edge snowfall
 * accumulation isolated from navigation icon/label composition.
 */
@Composable
fun FrostNavigationBar(
    currentDestination: FrostDestination,
    snowfallState: SnowfallState,
    onSelect: (FrostDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val glass = FrostbiteTheme.glass
    val shapes = FrostbiteTheme.shapes
    val isReducedMotion = FrostbiteTheme.isReducedMotion
    val airspaceDp = snowfallState.airspaceHeightDp.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
        // Frozen-glass navigation bar positioned below the snowfall airspace
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = airspaceDp)
                .clip(RoundedCornerShape(shapes.navBarTopCorner))
                .frostGlassSurface(
                    cornerRadius = shapes.navBarTopCorner,
                    colors = colors,
                    glass = glass,
                    showCornerFrost = true,
                )
                .padding(horizontal = 10.dp, vertical = 6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FrostDestination.entries.forEach { destination ->
                    val selected = destination == currentDestination
                    FrostNavItem(
                        destination = destination,
                        selected = selected,
                        onClick = { onSelect(destination) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // Isolated snowfall & accumulated snow ridge overlay along the bar's upper border
        Canvas(
            modifier = Modifier
                .matchParentSize(),
        ) {
            val barTopY = airspaceDp.toPx()
            snowfallState.draw(
                scope = this,
                barTopY = barTopY,
                colors = colors,
                showFallingParticles = !isReducedMotion,
            )
        }
    }
}

@Composable
private fun FrostNavItem(
    destination: FrostDestination,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val tint = if (selected) colors.iceBlue else colors.mutedIce
    val labelColor = if (selected) colors.crystalWhite else colors.mutedIce
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(16.dp))
            .semantics { this.selected = selected }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            )
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        FrostNavGlyph(
            destination = destination,
            tint = tint,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = destination.label,
            style = MaterialTheme.typography.labelSmall,
            color = labelColor,
        )
    }
}

@Composable
private fun FrostNavGlyph(
    destination: FrostDestination,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val stroke = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val w = size.width
        val h = size.height
        when (destination) {
            FrostDestination.HOME -> {
                val path = Path().apply {
                    moveTo(w * 0.15f, h * 0.48f)
                    lineTo(w * 0.50f, h * 0.15f)
                    lineTo(w * 0.85f, h * 0.48f)
                    lineTo(w * 0.85f, h * 0.86f)
                    lineTo(w * 0.15f, h * 0.86f)
                    close()
                }
                drawPath(path = path, color = tint, style = stroke)
            }
            FrostDestination.ICONS -> {
                val cell = w * 0.32f
                val r = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                drawRoundRect(tint, Offset(w * 0.12f, h * 0.12f), Size(cell, cell), r, style = stroke)
                drawRoundRect(tint, Offset(w * 0.56f, h * 0.12f), Size(cell, cell), r, style = stroke)
                drawRoundRect(tint, Offset(w * 0.12f, h * 0.56f), Size(cell, cell), r, style = stroke)
                drawRoundRect(tint, Offset(w * 0.56f, h * 0.56f), Size(cell, cell), r, style = stroke)
            }
            FrostDestination.SETTINGS -> {
                drawLine(tint, Offset(w * 0.14f, h * 0.30f), Offset(w * 0.86f, h * 0.30f), strokeWidth = stroke.width, cap = StrokeCap.Round)
                drawLine(tint, Offset(w * 0.14f, h * 0.70f), Offset(w * 0.86f, h * 0.70f), strokeWidth = stroke.width, cap = StrokeCap.Round)
                drawCircle(tint, radius = 2.6.dp.toPx(), center = Offset(w * 0.36f, h * 0.30f))
                drawCircle(tint, radius = 2.6.dp.toPx(), center = Offset(w * 0.64f, h * 0.70f))
            }
        }
    }
}
