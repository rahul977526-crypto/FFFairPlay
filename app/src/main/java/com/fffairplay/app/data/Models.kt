package com.fffairplay.app.data

enum class HackCategory(val title: String) {
    AIM("Aim & Combat"),
    VISION("Vision & Position"),
    MOVEMENT("Movement & Network"),
    CLIENT("Panels & Files")
}

data class HackTypeInfo(
    val id: String,
    val name: String,
    val category: HackCategory,
    val severity: String, // Critical / High / Medium
    val summary: String,
    val signsToSpot: List<String>,
    val legitVsHack: String,
    val evidenceTip: String,
    val garenaReportTag: String
)

data class BehaviorSignal(
    val id: String,
    val label: String,
    val weight: Int,
    val mappedHackId: String,
    val categoryLabel: String
)

data class SuspectReport(
    val id: String,
    val uid: String,
    val ign: String,
    val mode: String,
    val server: String,
    val hackTags: List<String>,
    val suspicionScore: Int,
    val notes: String,
    val hasClip: Boolean,
    val timestampMs: Long
)

data class DeviceRiskItem(
    val packageName: String,
    val appName: String,
    val matchedReason: String,
    val riskLevel: String // High / Advisory
)
