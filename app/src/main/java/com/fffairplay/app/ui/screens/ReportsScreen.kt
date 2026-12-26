package com.fffairplay.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fffairplay.app.data.SuspectReport
import com.fffairplay.app.ui.theme.CardDark
import com.fffairplay.app.ui.theme.DangerRed
import com.fffairplay.app.ui.theme.FlameOrange
import com.fffairplay.app.ui.theme.SafeGreen
import com.fffairplay.app.ui.theme.TextMain
import com.fffairplay.app.ui.theme.TextMuted
import com.fffairplay.app.ui.theme.WarnAmber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReportsScreen(
    reports: List<SuspectReport>,
    onCopyTicket: (SuspectReport, Int) -> Unit,
    onDelete: (String) -> Unit,
    onOpenSupport: () -> Unit,
    onOpenAntiHack: () -> Unit
) {
    val dateFmt = SimpleDateFormat("dd MMM • HH:mm", Locale.US)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                "Suspect Tracker (${reports.size})",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextMain
            )
            Text(
                "Spots repeat panel UIDs & formats official Garena tickets",
                fontSize = 12.sp,
                color = TextMuted
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onOpenSupport,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = FlameOrange)
                ) {
                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Garena Support", fontSize = 12.sp)
                }
                OutlinedButton(
                    onClick = onOpenAntiHack,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Anti-Hack Portal", color = SafeGreen, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(4.dp))
        }

        if (reports.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("No suspects logged yet", color = TextMain, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Use the Analyzer tab to score & log suspicious panel users with UID + evidence.",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        } else {
            items(reports, key = { it.id }) { report ->
                val seenCount = reports.count { it.uid == report.uid }
                val scoreColor = when {
                    report.suspicionScore >= 70 -> DangerRed
                    report.suspicionScore >= 45 -> FlameOrange
                    else -> WarnAmber
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    "UID: ${report.uid}" + if (report.ign.isNotBlank()) " (${report.ign})" else "",
                                    color = TextMain,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                                Text(
                                    "${dateFmt.format(Date(report.timestampMs))} • ${report.mode}",
                                    color = TextMuted,
                                    fontSize = 11.5.sp
                                )
                            }
                            Text(
                                "${report.suspicionScore}%",
                                color = scoreColor,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 18.sp
                            )
                        }

                        if (seenCount > 1) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "REPEAT OFFENDER • Seen $seenCount times",
                                color = DangerRed,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }

                        if (report.hackTags.isNotEmpty()) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                report.hackTags.joinToString(" • "),
                                color = FlameOrange,
                                fontSize = 12.sp
                            )
                        }

                        if (report.notes.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(report.notes, color = TextMuted, fontSize = 12.sp)
                        }

                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(onClick = { onCopyTicket(report, seenCount) }) {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Copy Ticket", fontSize = 12.sp)
                            }
                            IconButton(onClick = { onDelete(report.id) }) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = TextMuted)
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}
