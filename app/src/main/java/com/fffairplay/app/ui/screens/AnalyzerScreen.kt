package com.fffairplay.app.ui.screens

import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import com.fffairplay.app.data.HackEncyclopedia
import com.fffairplay.app.data.SuspectReport
import com.fffairplay.app.ui.theme.CardDark
import com.fffairplay.app.ui.theme.DangerRed
import com.fffairplay.app.ui.theme.FlameOrange
import com.fffairplay.app.ui.theme.SafeGreen
import com.fffairplay.app.ui.theme.TextMain
import com.fffairplay.app.ui.theme.TextMuted
import com.fffairplay.app.ui.theme.WarnAmber
import com.fffairplay.app.util.ReportFormatter
import java.util.UUID

@Composable
fun AnalyzerScreen(
    onSaveAndCopyReport: (SuspectReport) -> Unit
) {
    var selectedSignals by remember { mutableStateOf(setOf<String>()) }
    var uid by remember { mutableStateOf("") }
    var ign by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var selectedMode by remember { mutableStateOf(HackEncyclopedia.GAME_MODES.first()) }
    var selectedServer by remember { mutableStateOf(HackEncyclopedia.SERVERS.first()) }
    var hasClip by remember { mutableStateOf(false) }

    val score = remember(selectedSignals) {
        val raw = HackEncyclopedia.BEHAVIOR_SIGNALS
            .filter { it.id in selectedSignals }
            .sumOf { it.weight }
        raw.coerceAtMost(100)
    }

    val scoreColor = when {
        score >= 70 -> DangerRed
        score >= 45 -> FlameOrange
        score >= 22 -> WarnAmber
        else -> SafeGreen
    }

    val detectedTags = remember(selectedSignals) {
        val hackIds = HackEncyclopedia.BEHAVIOR_SIGNALS
            .filter { it.id in selectedSignals }
            .map { it.mappedHackId }
            .toSet()
        HackEncyclopedia.ALL_HACKS
            .filter { it.id in hackIds }
            .map { it.garenaReportTag }
            .distinct()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                "FF Anti-Panel Analyzer",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextMain
            )
            Text(
                "100% Ban-Safe • Zero game memory or file access",
                fontSize = 12.sp,
                color = SafeGreen
            )
            Spacer(Modifier.height(8.dp))

            // Score Card
            Card(
                colors = CardDefaults.cardColors(containerColor = CardDark),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("Suspicion Score", color = TextMuted, fontSize = 12.sp)
                            Text(
                                ReportFormatter.verdictLabel(score),
                                color = scoreColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        }
                        Text(
                            "$score%",
                            color = scoreColor,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { score / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = scoreColor
                    )
                    if (detectedTags.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Report as: ${detectedTags.joinToString(" • ")}",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Observed Match Behaviors",
                    color = TextMain,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
                if (selectedSignals.isNotEmpty()) {
                    TextButton(onClick = { selectedSignals = emptySet() }) {
                        Text("Reset", color = FlameOrange)
                    }
                }
            }
        }

        items(HackEncyclopedia.BEHAVIOR_SIGNALS, key = { it.id }) { sig ->
            val checked = sig.id in selectedSignals
            Card(
                colors = CardDefaults.cardColors(containerColor = CardDark),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        selectedSignals = if (checked) selectedSignals - sig.id
                        else selectedSignals + sig.id
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { isChecked ->
                            selectedSignals = if (isChecked) selectedSignals + sig.id
                            else selectedSignals - sig.id
                        }
                    )
                    Column(Modifier.weight(1f)) {
                        Text(sig.label, color = TextMain, fontSize = 13.sp)
                        Text("${sig.categoryLabel} • +${sig.weight} pts", color = TextMuted, fontSize = 11.sp)
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(6.dp))
            Text(
                "Quick Log Suspect (Creates Ticket)",
                color = TextMain,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = uid,
                onValueChange = { uid = it.filter { ch -> ch.isDigit() } },
                label = { Text("Suspect UID (numbers)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = ign,
                onValueChange = { ign = it },
                label = { Text("In-Game Name (optional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            Text("Mode", color = TextMuted, fontSize = 12.sp)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(HackEncyclopedia.GAME_MODES) { mode ->
                    FilterChip(
                        selected = selectedMode == mode,
                        onClick = { selectedMode = mode },
                        label = { Text(mode, fontSize = 12.sp) }
                    )
                }
            }
            Text("Server", color = TextMuted, fontSize = 12.sp)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(HackEncyclopedia.SERVERS) { srv ->
                    FilterChip(
                        selected = selectedServer == srv,
                        onClick = { selectedServer = srv },
                        label = { Text(srv, fontSize = 12.sp) }
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Short proof note (round/time/weapon)") },
                maxLines = 2,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { hasClip = !hasClip }
            ) {
                Checkbox(checked = hasClip, onCheckedChange = { hasClip = it })
                Text("I recorded a 15–30s spectator clip", color = TextMain, fontSize = 13.sp)
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    val cleanUid = uid.trim()
                    if (cleanUid.isNotEmpty()) {
                        onSaveAndCopyReport(
                            SuspectReport(
                                id = UUID.randomUUID().toString(),
                                uid = cleanUid,
                                ign = ign.trim(),
                                mode = selectedMode,
                                server = selectedServer,
                                hackTags = detectedTags,
                                suspicionScore = score,
                                notes = notes.trim(),
                                hasClip = hasClip,
                                timestampMs = System.currentTimeMillis()
                            )
                        )
                        uid = ""
                        ign = ""
                        notes = ""
                        hasClip = false
                        selectedSignals = emptySet()
                    }
                },
                enabled = uid.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = FlameOrange)
            ) {
                Icon(Icons.Rounded.AssignmentTurnedIn, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Save Log & Copy Garena Report", fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(8.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = CardDark.copy(alpha = 0.85f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Rounded.Info, contentDescription = null, tint = WarnAmber)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "No third-party app can stop another player's panel on Garena servers. Never install apps claiming to hook or block Free Fire — they trigger permanent account bans. Use structured proof + Garena's official Support portal instead.",
                        color = TextMuted,
                        fontSize = 11.5.sp,
                        lineHeight = 16.sp
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
