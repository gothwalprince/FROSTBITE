package com.thevengeance.frostbite.iconpack

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings

enum class LauncherSupportLevel(val label: String) {
    FULL_APPFILTER("Supports appfilter.xml Icon Packs"),
    ADAPTIVE_MONOCHROME_ONLY("System Monochrome Layer Only (Android 13+)"),
}

data class LauncherCompatibilityInfo(
    val name: String,
    val packageName: String,
    val supportLevel: LauncherSupportLevel,
    val notes: String,
    val isInstalled: Boolean = false,
)

sealed interface LauncherApplyOutcome {
    data class OpenedPicker(val launcherName: String, val message: String) : LauncherApplyOutcome
    data class ManualRequired(val launcherName: String, val instructions: String) : LauncherApplyOutcome
    data class Unsupported(val reason: String) : LauncherApplyOutcome
}

/**
 * Inspects installed launchers and dispatches standards-based icon pack intents
 * without fabricating success when OEM launchers require manual selection.
 */
object LauncherCompatibility {

    private val knownLaunchers = listOf(
        LauncherCompatibilityInfo(
            name = "ColorOS 17 / OxygenOS Launcher",
            packageName = "com.android.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Apply via Settings → Wallpaper & style → Icons → Custom → FROSTBITE. Disable 'Match wallpaper colors' if system dark/green themed icons override custom packs.",
        ),
        LauncherCompatibilityInfo(
            name = "Oplus Launcher (ColorOS / OxygenOS)",
            packageName = "com.oplus.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Apply via Wallpaper & style → Icons → Custom. Clear System Launcher cache if older cached icons persist.",
        ),
        LauncherCompatibilityInfo(
            name = "OPPO Launcher",
            packageName = "com.oppo.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Apply via Wallpaper & style → Icons → Custom.",
        ),
        LauncherCompatibilityInfo(
            name = "Nova Launcher",
            packageName = "com.teslacoilsw.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports direct apply intent and appfilter.xml.",
        ),
        LauncherCompatibilityInfo(
            name = "Lawnchair",
            packageName = "app.lawnchair",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports appfilter.xml icon packs in Home settings.",
        ),
        LauncherCompatibilityInfo(
            name = "Niagara Launcher",
            packageName = "bitpit.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports appfilter.xml icon packs in Look settings.",
        ),
        LauncherCompatibilityInfo(
            name = "Smart Launcher 6",
            packageName = "ginlemon.flowerfree",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports direct theme apply intent and appfilter.xml.",
        ),
        LauncherCompatibilityInfo(
            name = "Action Launcher",
            packageName = "com.actionlauncher.playstore",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports ADW/Nova intents and appfilter.xml.",
        ),
        LauncherCompatibilityInfo(
            name = "Hyperion Launcher",
            packageName = "projekt.launcher",
            supportLevel = LauncherSupportLevel.FULL_APPFILTER,
            notes = "Supports appfilter.xml and drawable-nodpi assets.",
        ),
        LauncherCompatibilityInfo(
            name = "Pixel Launcher (Stock)",
            packageName = "com.google.android.apps.nexuslauncher",
            supportLevel = LauncherSupportLevel.ADAPTIVE_MONOCHROME_ONLY,
            notes = "Does not support third-party appfilter.xml icon packs.",
        ),
    )

    fun inspectLaunchers(context: Context): List<LauncherCompatibilityInfo> {
        val pm = context.packageManager
        return knownLaunchers.map { entry ->
            entry.copy(isInstalled = isPackageInstalled(pm, entry.packageName))
        }.sortedByDescending { it.isInstalled }
    }

    fun applyToLauncher(context: Context): LauncherApplyOutcome {
        val pm = context.packageManager
        val defaultLauncherPkg = resolveDefaultLauncherPackage(pm)
        val installed = inspectLaunchers(context).filter { it.isInstalled }

        if (defaultLauncherPkg == "com.teslacoilsw.launcher" ||
            (defaultLauncherPkg == null && isPackageInstalled(pm, "com.teslacoilsw.launcher"))
        ) {
            val intent = Intent("com.teslacoilsw.launcher.APPLY_ICON_THEME").apply {
                setPackage("com.teslacoilsw.launcher")
                putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE", context.packageName)
                putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_NAME", "FROSTBITE")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            if (tryStartActivity(context, intent)) {
                return LauncherApplyOutcome.OpenedPicker(
                    launcherName = "Nova Launcher",
                    message = "Opened Nova Launcher's icon theme confirmation. Confirm in Nova to apply FROSTBITE.",
                )
            }
        }

        if (defaultLauncherPkg == "ginlemon.flowerfree" ||
            (defaultLauncherPkg == null && isPackageInstalled(pm, "ginlemon.flowerfree"))
        ) {
            val intent = Intent("ginlemon.smartlauncher.setGSLTHEME").apply {
                putExtra("package", context.packageName)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            if (tryStartActivity(context, intent)) {
                return LauncherApplyOutcome.OpenedPicker(
                    launcherName = "Smart Launcher",
                    message = "Opened Smart Launcher's theme picker. Confirm in Smart Launcher to apply FROSTBITE.",
                )
            }
        }

        val isOplusFamily = defaultLauncherPkg in setOf("com.android.launcher", "com.oplus.launcher", "com.oppo.launcher") ||
            installed.any { it.packageName in setOf("com.oplus.launcher", "com.oppo.launcher") }

        if (isOplusFamily) {
            val uxDesignIntent = Intent().apply {
                component = ComponentName("com.oplus.uxdesign", "com.oplus.uxdesign.personalization.PersonalizationActivity")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val displayFallback = Intent(Settings.ACTION_DISPLAY_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val openedSettings = tryStartActivity(context, uxDesignIntent) || tryStartActivity(context, displayFallback)
            val prefix = if (openedSettings) "Opened system settings. " else ""
            return LauncherApplyOutcome.ManualRequired(
                launcherName = "ColorOS 17 / OxygenOS Launcher",
                instructions = "${prefix}ColorOS does not expose a silent third-party apply API. Go to Settings → Wallpaper & style → Icons → Custom, disable 'Match wallpaper colors' if active, and select FROSTBITE.",
            )
        }

        if (defaultLauncherPkg == "com.google.android.apps.nexuslauncher") {
            return LauncherApplyOutcome.Unsupported(
                reason = "Pixel Launcher does not support third-party appfilter.xml icon packs. Install a compatible launcher (such as ColorOS/OxygenOS, Nova, Lawnchair, or Niagara) to apply FROSTBITE.",
            )
        }

        val compatible = installed.firstOrNull { it.supportLevel == LauncherSupportLevel.FULL_APPFILTER }
        if (compatible != null) {
            return LauncherApplyOutcome.ManualRequired(
                launcherName = compatible.name,
                instructions = "Open ${compatible.name} settings → Look & feel / Icon pack, and select FROSTBITE.",
            )
        }

        return LauncherApplyOutcome.Unsupported(
            reason = "No compatible third-party launcher was detected on this device. Install a launcher supporting appfilter.xml icon packs to apply FROSTBITE.",
        )
    }

    private fun resolveDefaultLauncherPackage(pm: PackageManager): String? {
        val homeIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        val resolved = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pm.resolveActivity(homeIntent, PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_DEFAULT_ONLY.toLong()))
        } else {
            @Suppress("DEPRECATION")
            pm.resolveActivity(homeIntent, PackageManager.MATCH_DEFAULT_ONLY)
        }
        return resolved?.activityInfo?.packageName
    }

    private fun tryStartActivity(context: Context, intent: Intent): Boolean {
        return runCatching {
            val resolved = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.packageManager.resolveActivity(intent, PackageManager.ResolveInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                context.packageManager.resolveActivity(intent, 0)
            }
            if (resolved != null) {
                context.startActivity(intent)
                true
            } else {
                false
            }
        }.getOrDefault(false)
    }

    private fun isPackageInstalled(pm: PackageManager, packageName: String): Boolean {
        return runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(packageName, 0)
            }
            true
        }.getOrDefault(false)
    }
}
