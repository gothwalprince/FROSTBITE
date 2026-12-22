package com.frostbite.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TemporaryDarkColorScheme = darkColorScheme(
    background = Color(0xFF0E1116),
    surface = Color(0xFF0E1116),
    onBackground = Color(0xFFE6EDF3),
    onSurface = Color(0xFFE6EDF3),
)

/**
 * Temporary dark Material 3 theme for the initial FROSTBITE foundation.
 */
@Composable
fun FrostbiteTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = TemporaryDarkColorScheme,
        typography = Typography,
        content = content,
    )
}
