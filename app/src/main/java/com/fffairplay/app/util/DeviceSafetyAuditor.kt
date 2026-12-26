package com.fffairplay.app.util

import android.content.Context
import android.content.pm.ApplicationInfo
import com.fffairplay.app.data.DeviceRiskItem

/**
 * Strictly read-only, on-device safety audit that helps players keep their OWN phone
 * clean from risky overlay/modding/cloner/injector apps that could trigger an accidental
 * Garena anti-cheat ban. Never touches Free Fire files, memory, or network traffic.
 */
object DeviceSafetyAuditor {
    private data class RiskSignature(val keyword: String, val reason: String, val level: String)

    private val HIGH_RISK_KEYWORDS = listOf(
        RiskSignature("ffh4x", "Known Free Fire cheat/panel keyword", "High"),
        RiskSignature("regedit", "Registry/aim-tweak tool (ban risk)", "High"),
        RiskSignature("modmenu", "Mod menu / cheat overlay keyword", "High"),
        RiskSignature("gameguardian", "Memory editor tool (ban risk)", "High"),
        RiskSignature("luckypatcher", "APK tampering tool (ban risk)", "High"),
        RiskSignature("injector", "File/script injector keyword", "High"),
        RiskSignature("aimbot", "Aimbot / cheat keyword", "High"),
        RiskSignature("wallhack", "Wallhack / ESP keyword", "High"),
        RiskSignature("headshotpanel", "Unofficial panel keyword", "High"),
        RiskSignature("scriptff", "Script tampering keyword", "High")
    )

    private val ADVISORY_KEYWORDS = listOf(
        RiskSignature("gfx", "GFX config tool (verify it does not edit game files)", "Advisory"),
        RiskSignature("autoclicker", "Auto-clicker / macro utility (avoid in ranked games)", "Advisory"),
        RiskSignature("parallelspace", "App cloner / virtual space (can trigger anti-cheat)", "Advisory"),
        RiskSignature("virtualxposed", "Virtual framework (high false-ban risk)", "Advisory"),
        RiskSignature("fakegps", "Location spoofing tool", "Advisory"),
        RiskSignature("macro", "Macro / automation tool (avoid with Free Fire)", "Advisory"),
        RiskSignature("panel", "Contains 'panel' — ignore if legit utility", "Advisory")
    )

    fun scanInstalledUserApps(context: Context): List<DeviceRiskItem> {
        val pm = context.packageManager
        val selfPkg = context.packageName
        val results = mutableListOf<DeviceRiskItem>()

        val apps = pm.getInstalledApplications(0)
        for (info in apps) {
            if (info.packageName == selfPkg) continue
            // Skip core system apps
            if ((info.flags and ApplicationInfo.FLAG_SYSTEM) != 0) continue

            val label = pm.getApplicationLabel(info).toString()
            val haystack = (info.packageName + " " + label).lowercase().replace(" ", "")

            val hit = HIGH_RISK_KEYWORDS.firstOrNull { haystack.contains(it.keyword) }
                ?: ADVISORY_KEYWORDS.firstOrNull { haystack.contains(it.keyword) }

            if (hit != null) {
                results.add(
                    DeviceRiskItem(
                        packageName = info.packageName,
                        appName = label,
                        matchedReason = hit.reason,
                        riskLevel = hit.level
                    )
                )
            }
        }
        return results.sortedWith(compareBy({ it.riskLevel != "High" }, { it.appName.lowercase() }))
    }
}
