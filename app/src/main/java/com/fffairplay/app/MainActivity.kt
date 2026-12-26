package com.fffairplay.app

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.fffairplay.app.data.DeviceRiskItem
import com.fffairplay.app.ui.screens.AnalyzerScreen
import com.fffairplay.app.ui.screens.HacksGuideScreen
import com.fffairplay.app.ui.screens.ReportsScreen
import com.fffairplay.app.ui.screens.SafetyScreen
import com.fffairplay.app.ui.theme.BgDark
import com.fffairplay.app.ui.theme.CardDark
import com.fffairplay.app.ui.theme.FairPlayTheme
import com.fffairplay.app.util.DeviceSafetyAuditor
import com.fffairplay.app.util.ReportFormatter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    private val app get() = application as FairPlayApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FairPlayTheme {
                val scope = rememberCoroutineScope()
                val reports by app.suspectRepo.reports.collectAsState()
                var selectedTab by remember { mutableIntStateOf(0) }
                var hasScanned by remember { mutableStateOf(false) }
                var risks by remember { mutableStateOf<List<DeviceRiskItem>>(emptyList()) }

                Scaffold(
                    containerColor = BgDark,
                    bottomBar = {
                        NavigationBar(containerColor = CardDark) {
                            NavigationBarItem(
                                selected = selectedTab == 0,
                                onClick = { selectedTab = 0 },
                                icon = { Icon(Icons.Rounded.FactCheck, contentDescription = null) },
                                label = { Text("Analyzer") }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                icon = { Icon(Icons.Rounded.MenuBook, contentDescription = null) },
                                label = { Text("Hacks") }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 2,
                                onClick = { selectedTab = 2 },
                                icon = { Icon(Icons.Rounded.Assessment, contentDescription = null) },
                                label = { Text("Reports") }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 3,
                                onClick = { selectedTab = 3 },
                                icon = { Icon(Icons.Rounded.Security, contentDescription = null) },
                                label = { Text("Safety") }
                            )
                        }
                    }
                ) { padding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                    ) {
                        when (selectedTab) {
                            0 -> AnalyzerScreen(
                                onSaveAndCopyReport = { report ->
                                    app.suspectRepo.addReport(report)
                                    val count = app.suspectRepo.countByUid(report.uid)
                                    copyToClipboard(
                                        ReportFormatter.buildSupportTicketText(report, count)
                                    )
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Saved & report copied! Paste in Garena Support.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                    selectedTab = 2
                                }
                            )
                            1 -> HacksGuideScreen()
                            2 -> ReportsScreen(
                                reports = reports,
                                onCopyTicket = { report, seenCount ->
                                    copyToClipboard(
                                        ReportFormatter.buildSupportTicketText(report, seenCount)
                                    )
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Official ticket copied!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                onDelete = { app.suspectRepo.deleteReport(it) },
                                onOpenSupport = { openUrl(ReportFormatter.GARENA_SUPPORT_URL) },
                                onOpenAntiHack = { openUrl(ReportFormatter.GARENA_ANTI_HACK_URL) }
                            )
                            3 -> SafetyScreen(
                                hasScanned = hasScanned,
                                risks = risks,
                                onRunScan = {
                                    scope.launch {
                                        risks = withContext(Dispatchers.IO) {
                                            DeviceSafetyAuditor.scanInstalledUserApps(this@MainActivity)
                                        }
                                        hasScanned = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun copyToClipboard(text: String) {
        val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("Free Fire Report", text))
    }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            Toast.makeText(this, "Could not open browser", Toast.LENGTH_SHORT).show()
        }
    }
}
