package com.frostbite.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.frostbite.app.ui.home.HomeRoute
import com.frostbite.app.ui.theme.FrostbiteTheme

/**
 * Single-activity entry point for FROSTBITE.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FrostbiteTheme {
                HomeRoute()
            }
        }
    }
}
