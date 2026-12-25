package com.thevengeance.frostbite.ui.animations

import android.content.Context
import android.database.ContentObserver
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

/**
 * Extensible reduced-motion state combining system and user accessibility signals.
 */
@Immutable
data class ReducedMotionState(
    val systemAnimationsDisabled: Boolean = false,
    val userPreferenceOverride: Boolean? = null,
) {
    val isReducedMotion: Boolean
        get() = userPreferenceOverride ?: systemAnimationsDisabled
}

val LocalReducedMotion = staticCompositionLocalOf { ReducedMotionState() }

/**
 * Observes system animation scale reactively and merges optional app-level accessibility overrides.
 */
@Composable
fun rememberReducedMotionState(
    userPreferenceOverride: Boolean? = null,
): ReducedMotionState {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var systemDisabled by remember(context) {
        mutableStateOf(readSystemAnimationsDisabled(context))
    }

    DisposableEffect(context, lifecycleOwner) {
        val resolver = context.contentResolver
        val observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean) {
                systemDisabled = readSystemAnimationsDisabled(context)
            }
        }
        val uri = Settings.Global.getUriFor(Settings.Global.ANIMATOR_DURATION_SCALE)
        if (uri != null) {
            resolver.registerContentObserver(uri, false, observer)
        }

        val lifecycleObserver = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                systemDisabled = readSystemAnimationsDisabled(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(lifecycleObserver)

        onDispose {
            resolver.unregisterContentObserver(observer)
            lifecycleOwner.lifecycle.removeObserver(lifecycleObserver)
        }
    }

    return remember(systemDisabled, userPreferenceOverride) {
        ReducedMotionState(
            systemAnimationsDisabled = systemDisabled,
            userPreferenceOverride = userPreferenceOverride,
        )
    }
}

private fun readSystemAnimationsDisabled(context: Context): Boolean {
    return runCatching {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }.getOrDefault(false)
}
