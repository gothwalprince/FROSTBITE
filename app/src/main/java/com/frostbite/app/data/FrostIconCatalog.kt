package com.frostbite.app.data

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.frostbite.app.R

enum class FrostIconCategory(val label: String) {
    ALL("All"),
    SOCIAL("Social"),
    PRODUCTIVITY("Productivity"),
    ENTERTAINMENT("Entertainment"),
    UTILITIES("Utilities"),
    FINANCE("Finance"),
    SYSTEM("System"),
    CREATIVITY("Creativity"),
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
 * Single source of truth for the 36 approved FROSTBITE icon artworks
 * (6 original + 30 v1.1.0 additions).
 */
object FrostIconCatalog {
    val icons: List<FrostIconItem> = listOf(
        // Original 6 Approved Icons
        FrostIconItem("fb_google_messages", "Google Messages", FrostIconCategory.SOCIAL, "com.google.android.apps.messaging", "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity", "fb_google_messages", R.drawable.fb_google_messages),
        FrostIconItem("fb_instagram", "Instagram", FrostIconCategory.SOCIAL, "com.instagram.android", "com.instagram.android/com.instagram.android.activity.MainTabActivity", "fb_instagram", R.drawable.fb_instagram),
        FrostIconItem("fb_strava", "Strava", FrostIconCategory.UTILITIES, "com.strava", "com.strava/com.strava.MainActivity", "fb_strava", R.drawable.fb_strava),
        FrostIconItem("fb_telegram", "Telegram", FrostIconCategory.SOCIAL, "org.telegram.messenger", "org.telegram.messenger/org.telegram.ui.LaunchActivity", "fb_telegram", R.drawable.fb_telegram),
        FrostIconItem("fb_whatsapp", "WhatsApp", FrostIconCategory.SOCIAL, "com.whatsapp", "com.whatsapp/com.whatsapp.Main", "fb_whatsapp", R.drawable.fb_whatsapp),
        FrostIconItem("fb_x", "X", FrostIconCategory.SOCIAL, "com.twitter.android", "com.twitter.android/com.twitter.android.StartActivity", "fb_x", R.drawable.fb_x),

        // Additional 30 Approved Icons
        FrostIconItem("fb_apple_music", "Apple Music", FrostIconCategory.ENTERTAINMENT, "com.apple.android.music", "com.apple.android.music/com.apple.android.music.onboarding.activities.SplashActivity", "fb_apple_music", R.drawable.fb_apple_music),
        FrostIconItem("fb_bgmi", "BGMI", FrostIconCategory.ENTERTAINMENT, "com.pubg.imobile", "com.pubg.imobile/com.epicgames.ue4.SplashActivity", "fb_bgmi", R.drawable.fb_bgmi),
        FrostIconItem("fb_bitchord", "Bitchord", FrostIconCategory.SOCIAL, "Pending package verification", "Pending package verification", "fb_bitchord", R.drawable.fb_bitchord),
        FrostIconItem("fb_blablacar", "BlaBlaCar", FrostIconCategory.UTILITIES, "com.comuto", "com.comuto/com.comuto.main.MainActivity", "fb_blablacar", R.drawable.fb_blablacar),
        FrostIconItem("fb_codm", "Call of Duty", FrostIconCategory.ENTERTAINMENT, "com.activision.callofduty.shooter", "com.activision.callofduty.shooter/com.tencent.tmgp.cod.CODMainActivity", "fb_codm", R.drawable.fb_codm),
        FrostIconItem("fb_camera", "Camera", FrostIconCategory.SYSTEM, "com.oplus.camera", "com.oplus.camera/com.oplus.camera.Camera", "fb_camera", R.drawable.fb_camera),
        FrostIconItem("fb_chatgpt", "ChatGPT", FrostIconCategory.PRODUCTIVITY, "com.openai.chatgpt", "com.openai.chatgpt/com.openai.chatgpt.MainActivity", "fb_chatgpt", R.drawable.fb_chatgpt),
        FrostIconItem("fb_chrome", "Chrome", FrostIconCategory.UTILITIES, "com.android.chrome", "com.android.chrome/com.google.android.apps.chrome.Main", "fb_chrome", R.drawable.fb_chrome),
        FrostIconItem("fb_claude", "Claude", FrostIconCategory.PRODUCTIVITY, "com.anthropic.claude", "com.anthropic.claude/com.anthropic.claude.MainActivity", "fb_claude", R.drawable.fb_claude),
        FrostIconItem("fb_facebook", "Facebook", FrostIconCategory.SOCIAL, "com.facebook.katana", "com.facebook.katana/com.facebook.katana.LoginActivity", "fb_facebook", R.drawable.fb_facebook),
        FrostIconItem("fb_free_fire", "Free Fire", FrostIconCategory.ENTERTAINMENT, "com.dts.freefireth", "com.dts.freefireth/com.dts.freefireth.FFMainActivity", "fb_free_fire", R.drawable.fb_free_fire),
        FrostIconItem("fb_gemini", "Gemini", FrostIconCategory.PRODUCTIVITY, "com.google.android.apps.bard", "com.google.android.apps.bard/com.google.android.apps.bard.shellapp.BardEntryPointActivity", "fb_gemini", R.drawable.fb_gemini),
        FrostIconItem("fb_gmail", "Gmail", FrostIconCategory.PRODUCTIVITY, "com.google.android.gm", "com.google.android.gm/com.google.android.gm.ConversationListActivityGmail", "fb_gmail", R.drawable.fb_gmail),
        FrostIconItem("fb_google", "Google", FrostIconCategory.UTILITIES, "com.google.android.googlequicksearchbox", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.SearchActivity", "fb_google", R.drawable.fb_google),
        FrostIconItem("fb_google_photos", "Google Photos", FrostIconCategory.CREATIVITY, "com.google.android.apps.photos", "com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity", "fb_google_photos", R.drawable.fb_google_photos),
        FrostIconItem("fb_google_wallet", "Google Wallet", FrostIconCategory.FINANCE, "com.google.android.apps.walletnfcrel", "com.google.android.apps.walletnfcrel/com.google.commerce.tapandpay.android.cardlist.CardListActivity", "fb_google_wallet", R.drawable.fb_google_wallet),
        FrostIconItem("fb_grok", "Grok", FrostIconCategory.PRODUCTIVITY, "ai.x.grok", "ai.x.grok/ai.x.grok.MainActivity", "fb_grok", R.drawable.fb_grok),
        FrostIconItem("fb_kotak_811", "Kotak 811", FrostIconCategory.FINANCE, "com.kotak811mobilebankingapp.instabanking.ui", "com.kotak811mobilebankingapp.instabanking.ui/com.kotak811mobilebankingapp.instabanking.ui.SplashActivity", "fb_kotak_811", R.drawable.fb_kotak_811),
        FrostIconItem("fb_mind_piolet", "Mind Piolet", FrostIconCategory.PRODUCTIVITY, "Pending package verification", "Pending package verification", "fb_mind_piolet", R.drawable.fb_mind_piolet),
        FrostIconItem("fb_netflix", "Netflix", FrostIconCategory.ENTERTAINMENT, "com.netflix.mediaclient", "com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity", "fb_netflix", R.drawable.fb_netflix),
        FrostIconItem("fb_oneplus_notes", "OnePlus Notes", FrostIconCategory.PRODUCTIVITY, "com.coloros.note", "com.coloros.note/com.nearme.note.main.MainActivity", "fb_oneplus_notes", R.drawable.fb_oneplus_notes),
        FrostIconItem("fb_phone_manager", "Phone Manager", FrostIconCategory.SYSTEM, "com.coloros.phonemanager", "com.coloros.phonemanager/com.coloros.phonemanager.MainActivity", "fb_phone_manager", R.drawable.fb_phone_manager),
        FrostIconItem("fb_pinterest", "Pinterest", FrostIconCategory.SOCIAL, "com.pinterest", "com.pinterest/com.pinterest.activity.PinterestActivity", "fb_pinterest", R.drawable.fb_pinterest),
        FrostIconItem("fb_reddit", "Reddit", FrostIconCategory.SOCIAL, "com.reddit.frontpage", "com.reddit.frontpage/com.reddit.launch.main.MainActivity", "fb_reddit", R.drawable.fb_reddit),
        FrostIconItem("fb_settings", "Settings", FrostIconCategory.SYSTEM, "com.android.settings", "com.android.settings/com.android.settings.Settings", "fb_settings", R.drawable.fb_settings),
        FrostIconItem("fb_snapchat", "Snapchat", FrostIconCategory.SOCIAL, "com.snapchat.android", "com.snapchat.android/com.snapchat.android.LandingPageActivity", "fb_snapchat", R.drawable.fb_snapchat),
        FrostIconItem("fb_spotify", "Spotify", FrostIconCategory.ENTERTAINMENT, "com.spotify.music", "com.spotify.music/com.spotify.music.MainActivity", "fb_spotify", R.drawable.fb_spotify),
        FrostIconItem("fb_yono_sbi", "YONO SBI", FrostIconCategory.FINANCE, "com.sbi.lotusintouch", "com.sbi.lotusintouch/com.sbi.lotusintouch.MainActivity", "fb_yono_sbi", R.drawable.fb_yono_sbi),
        FrostIconItem("fb_youtube", "YouTube", FrostIconCategory.ENTERTAINMENT, "com.google.android.youtube", "com.google.android.youtube/com.google.android.youtube.app.honeycomb.Shell\$HomeActivity", "fb_youtube", R.drawable.fb_youtube),
        FrostIconItem("fb_youtube_music", "YouTube Music", FrostIconCategory.ENTERTAINMENT, "com.google.android.apps.youtube.music", "com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity", "fb_youtube_music", R.drawable.fb_youtube_music),
    )
}
