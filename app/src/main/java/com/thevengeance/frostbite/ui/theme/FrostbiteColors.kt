package com.thevengeance.frostbite.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Official FROSTBITE Frozen Glass color palette and semantic surface tokens.
 */
@Immutable
data class FrostbiteColorTokens(
    val obsidian: Color = Color(0xFF050608),
    val deepIce: Color = Color(0xFF0B1119),
    val glassSurface: Color = Color(0xFF141E2A),
    val iceBlue: Color = Color(0xFFB9DDF8),
    val frostSilver: Color = Color(0xFFDCE9F5),
    val mutedIce: Color = Color(0xFF8499AC),
    val crystalWhite: Color = Color(0xFFF5FAFF),
    val glassFillTop: Color = Color(0xCC182433),
    val glassFillBottom: Color = Color(0xBF0F1722),
    val borderHighlight: Color = Color(0x66B9DDF8),
    val borderMid: Color = Color(0x33DCE9F5),
    val borderShadow: Color = Color(0x268499AC),
    val innerReflection: Color = Color(0x14F5FAFF),
    val frostAccent: Color = Color(0x47B9DDF8),
    val ambientGlow: Color = Color(0x1FB9DDF8),
)

val FrostbiteColors = FrostbiteColorTokens()

val LocalFrostbiteColors = staticCompositionLocalOf { FrostbiteColors }
