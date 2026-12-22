package com.frostbite.app.data

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.frostbite.app.R

enum class FrostIconCategory(val label: String) {
    ALL("All"),
    SOCIAL("Social"),
    UTILITIES("Utilities"),
}

@Immutable
data class FrostIconItem(
    val id: String,
    val name: String,
    val category: FrostIconCategory,
    val packageName: String,
    val componentName: String,
    val drawableName: String,
    @param:DrawableRes val iconRes: Int,
)

/**
 * Single source of truth for the 6 approved FROSTBITE icon artworks.
 */
object FrostIconCatalog {
    val icons: List<FrostIconItem> = listOf(
        FrostIconItem(
            id = "fb_google_messages",
            name = "Google Messages",
            category = FrostIconCategory.SOCIAL,
            packageName = "com.google.android.apps.messaging",
            componentName = "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity",
            drawableName = "fb_google_messages",
            iconRes = R.drawable.fb_google_messages,
        ),
        FrostIconItem(
            id = "fb_instagram",
            name = "Instagram",
            category = FrostIconCategory.SOCIAL,
            packageName = "com.instagram.android",
            componentName = "com.instagram.android/com.instagram.android.activity.MainTabActivity",
            drawableName = "fb_instagram",
            iconRes = R.drawable.fb_instagram,
        ),
        FrostIconItem(
            id = "fb_strava",
            name = "Strava",
            category = FrostIconCategory.UTILITIES,
            packageName = "com.strava",
            componentName = "com.strava/com.strava.MainActivity",
            drawableName = "fb_strava",
            iconRes = R.drawable.fb_strava,
        ),
        FrostIconItem(
            id = "fb_telegram",
            name = "Telegram",
            category = FrostIconCategory.SOCIAL,
            packageName = "org.telegram.messenger",
            componentName = "org.telegram.messenger/org.telegram.ui.LaunchActivity",
            drawableName = "fb_telegram",
            iconRes = R.drawable.fb_telegram,
        ),
        FrostIconItem(
            id = "fb_whatsapp",
            name = "WhatsApp",
            category = FrostIconCategory.SOCIAL,
            packageName = "com.whatsapp",
            componentName = "com.whatsapp/com.whatsapp.Main",
            drawableName = "fb_whatsapp",
            iconRes = R.drawable.fb_whatsapp,
        ),
        FrostIconItem(
            id = "fb_x",
            name = "X",
            category = FrostIconCategory.SOCIAL,
            packageName = "com.twitter.android",
            componentName = "com.twitter.android/com.twitter.android.StartActivity",
            drawableName = "fb_x",
            iconRes = R.drawable.fb_x,
        ),
    )
}
