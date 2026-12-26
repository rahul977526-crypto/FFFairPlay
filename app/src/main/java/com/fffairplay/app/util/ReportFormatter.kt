package com.fffairplay.app.util

import com.fffairplay.app.data.SuspectReport
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object ReportFormatter {
    const val GARENA_SUPPORT_URL = "https://ff.garena.com/support/"
    const val GARENA_ANTI_HACK_URL = "https://ff.garena.com/en/anti-hack/"

    fun buildSupportTicketText(report: SuspectReport, seenCount: Int): String {
        val dt = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date(report.timestampMs))
        val tagsText = if (report.hackTags.isEmpty()) "Suspicious Third-Party Software"
        else report.hackTags.joinToString(", ")

        return buildString {
            appendLine("=== Free Fire Fair-Play Hacker Report ===")
            appendLine("Suspect UID: ${report.uid}")
            if (report.ign.isNotBlank()) appendLine("In-Game Name: ${report.ign}")
            appendLine("Game Mode: ${report.mode}")
            appendLine("Server/Region: ${report.server}")
            appendLine("Date & Time: $dt")
            appendLine("Suspected Hack(s): $tagsText")
            appendLine("Confidence Score: ${report.suspicionScore}/100")
            if (seenCount > 1) {
                appendLine("Repeat Offender Note: Encountered $seenCount times in logged matches.")
            }
            if (report.notes.isNotBlank()) {
                appendLine("Observed Evidence: ${report.notes}")
            }
            appendLine(
                if (report.hasClip) "Video Proof: Screen recording ready to attach."
                else "Video Proof: Please attach a 15-30s spectator clip if available."
            )
            appendLine("Request: Please review this account's match logs and telemetry for unauthorized panel/mod use.")
        }.trim()
    }

    fun verdictLabel(score: Int): String = when {
        score >= 70 -> "Blatant Cheater (Strong Report)"
        score >= 45 -> "Likely Panel User (Record Clip)"
        score >= 22 -> "Watch Closely (Could Be Skill/Desync)"
        else -> "Low Suspicion (Avoid False Report)"
    }
}
