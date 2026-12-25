package com.thevengeance.frostbite.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Motion timing and easing tokens for restrained frozen-glass transitions.
 */
@Immutable
data class FrostbiteMotionTokens(
    val shortDurationMs: Int = 180,
    val mediumDurationMs: Int = 320,
    val revealDurationMs: Int = 650,
    val standardEasing: Easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f),
)

val FrostbiteMotion = FrostbiteMotionTokens()

val LocalFrostbiteMotion = staticCompositionLocalOf { FrostbiteMotion }
