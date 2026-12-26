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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fffairplay.app.data.DeviceRiskItem
import com.fffairplay.app.ui.theme.CardDark
import com.fffairplay.app.ui.theme.DangerRed
import com.fffairplay.app.ui.theme.FlameOrange
import com.fffairplay.app.ui.theme.SafeGreen
import com.fffairplay.app.ui.theme.TextMain
import com.fffairplay.app.ui.theme.TextMuted
import com.fffairplay.app.ui.theme.WarnAmber

@Composable
fun SafetyScreen(
    hasScanned: Boolean,
    risks: List<DeviceRiskItem>,
    onRunScan: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                "My Device Ban-Safety Audit",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextMain
            )
            Text(
                "Checks your own phone for risky overlay/mod/cloner apps that could cause a false Garena ban.",
                fontSize = 12.sp,
                color = TextMuted
            )
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = onRunScan,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = SafeGreen)
            ) {
                Icon(Icons.Rounded.Security, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(if (hasScanned) "Re-Scan Installed Apps" else "Run Safety Audit", fontWeight = FontWeight.Bold)
            }
        }

        if (hasScanned && risks.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SafeGreen)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("All Clear!", color = SafeGreen, fontWeight = FontWeight.Bold)
                            Text(
                                "No known risky panel/regedit/mod/cloner keywords detected among installed user apps.",
                                color = TextMuted,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        } else {
            items(risks, key = { it.packageName }) { item ->
                val color = if (item.riskLevel == "High") DangerRed else WarnAmber
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Rounded.Warning, contentDescription = null, tint = color)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                "${item.appName} • ${item.riskLevel}",
                                color = color,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(item.packageName, color = TextMuted, fontSize = 11.sp)
                            Spacer(Modifier.height(2.dp))
                            Text(item.matchedReason, color = TextMain, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(6.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = CardDark),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text(
                        "Fair-Play Account Safety Rules",
                        color = FlameOrange,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(6.dp))
                    Text("• Never download 'regedit', 'headshot config', 'panel APK', or GFX editors.", color = TextMain, fontSize = 12.sp)
                    Text("• Never team up intentionally with a known panel user (squadmates can also get penalized).", color = TextMain, fontSize = 12.sp)
                    Text("• Always install Free Fire / Free Fire MAX from official app stores only.", color = TextMain, fontSize = 12.sp)
                    Text("• Note: Keyword audit is advisory and runs 100% offline on your phone.", color = TextMuted, fontSize = 11.5.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
