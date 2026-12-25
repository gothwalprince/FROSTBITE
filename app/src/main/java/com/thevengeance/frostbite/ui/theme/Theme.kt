package com.thevengeance.frostbite.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.thevengeance.frostbite.ui.animations.LocalReducedMotion
import com.thevengeance.frostbite.ui.animations.rememberReducedMotionState

private val FrostbiteMaterialDarkScheme = darkColorScheme(
    primary = FrostbiteColors.iceBlue,
    onPrimary = FrostbiteColors.obsidian,
    secondary = FrostbiteColors.frostSilver,
    onSecondary = FrostbiteColors.obsidian,
    tertiary = FrostbiteColors.mutedIce,
    background = FrostbiteColors.obsidian,
    onBackground = FrostbiteColors.crystalWhite,
    surface = FrostbiteColors.deepIce,
    onSurface = FrostbiteColors.crystalWhite,
    surfaceVariant = FrostbiteColors.glassSurface,
    onSurfaceVariant = FrostbiteColors.frostSilver,
    outline = FrostbiteColors.borderHighlight,
    outlineVariant = FrostbiteColors.borderShadow,
)

/**
 * Root theme providing Material 3 foundation and centralized FROSTBITE design tokens.
 */
@Composable
fun FrostbiteTheme(
    userReducedMotionOverride: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val reducedMotionState = rememberReducedMotionState(
        userPreferenceOverride = userReducedMotionOverride,
    )

    CompositionLocalProvider(
        LocalFrostbiteColors provides FrostbiteColors,
        LocalFrostbiteShapes provides FrostbiteShapes,
        LocalFrostbiteSpacing provides FrostbiteSpacing,
        LocalFrostbiteGlass provides FrostbiteGlass,
        LocalFrostbiteMotion provides FrostbiteMotion,
        LocalReducedMotion provides reducedMotionState,
    ) {
        MaterialTheme(
            colorScheme = FrostbiteMaterialDarkScheme,
            typography = FrostbiteTypography,
            shapes = FrostbiteMaterialShapes,
            content = content,
        )
    }
}

/**
 * Convenience accessor for FROSTBITE design system tokens.
 */
object FrostbiteTheme {
    val colors: FrostbiteColorTokens
        @Composable get() = LocalFrostbiteColors.current

    val shapes: FrostbiteShapeTokens
        @Composable get() = LocalFrostbiteShapes.current

    val spacing: FrostbiteSpacingTokens
        @Composable get() = LocalFrostbiteSpacing.current

    val glass: FrostbiteGlassTokens
        @Composable get() = LocalFrostbiteGlass.current

    val motion: FrostbiteMotionTokens
        @Composable get() = LocalFrostbiteMotion.current

    val isReducedMotion: Boolean
        @Composable get() = LocalReducedMotion.current.isReducedMotion
}
