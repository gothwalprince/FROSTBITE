package com.thevengeance.frostbite.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Shape tokens for FROSTBITE frozen-glass surfaces.
 */
@Immutable
data class FrostbiteShapeTokens(
    val cardCornerRadius: Dp = 22.dp,
    val card: RoundedCornerShape = RoundedCornerShape(22.dp),
    val searchBar: RoundedCornerShape = RoundedCornerShape(16.dp),
    val chip: RoundedCornerShape = RoundedCornerShape(14.dp),
    val button: RoundedCornerShape = RoundedCornerShape(16.dp),
    val dialog: RoundedCornerShape = RoundedCornerShape(26.dp),
    val iconTile: RoundedCornerShape = RoundedCornerShape(18.dp),
    val navBarTopCorner: Dp = 24.dp,
)

val FrostbiteShapes = FrostbiteShapeTokens()

val FrostbiteMaterialShapes = Shapes(
    small = FrostbiteShapes.chip,
    medium = FrostbiteShapes.card,
    large = FrostbiteShapes.dialog,
)

val LocalFrostbiteShapes = staticCompositionLocalOf { FrostbiteShapes }
