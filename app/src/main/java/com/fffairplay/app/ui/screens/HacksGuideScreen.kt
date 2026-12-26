package com.fffairplay.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fffairplay.app.data.HackCategory
import com.fffairplay.app.data.HackEncyclopedia
import com.fffairplay.app.ui.theme.CardDark
import com.fffairplay.app.ui.theme.DangerRed
import com.fffairplay.app.ui.theme.FlameOrange
import com.fffairplay.app.ui.theme.InfoBlue
import com.fffairplay.app.ui.theme.SafeGreen
import com.fffairplay.app.ui.theme.TextMain
import com.fffairplay.app.ui.theme.TextMuted
import com.fffairplay.app.ui.theme.WarnAmber

@Composable
fun HacksGuideScreen() {
    var selectedCat by remember { mutableStateOf<HackCategory?>(null) }
    val filtered = remember(selectedCat) {
        if (selectedCat == null) HackEncyclopedia.ALL_HACKS
        else HackEncyclopedia.ALL_HACKS.filter { it.category == selectedCat }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                "Hack & Panel Encyclopedia",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextMain
            )
            Text(
                "${HackEncyclopedia.ALL_HACKS.size} researched Free Fire cheat types + Pro vs Hack guide",
                fontSize = 12.sp,
                color = TextMuted
            )
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedCat == null,
                        onClick = { selectedCat = null },
                        label = { Text("All") }
                    )
                }
                items(HackCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCat == cat,
                        onClick = { selectedCat = cat },
                        label = { Text(cat.title) }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { hack ->
            val sevColor = when (hack.severity) {
                "Critical" -> DangerRed
                "High" -> FlameOrange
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
                        Text(
                            hack.name,
                            color = TextMain,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            hack.severity,
                            color = sevColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(hack.summary, color = TextMuted, fontSize = 12.5.sp, lineHeight = 17.sp)

                    Spacer(Modifier.height(8.dp))
                    Text("Signs to Spot:", color = InfoBlue, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    hack.signsToSpot.forEach { sign ->
                        Text("• $sign", color = TextMain, fontSize = 12.sp, lineHeight = 16.sp)
                    }

                    Spacer(Modifier.height(8.dp))
                    Text("Pro vs Hacker:", color = SafeGreen, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    Text(hack.legitVsHack, color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)

                    Spacer(Modifier.height(6.dp))
                    Text("Evidence Tip: ${hack.evidenceTip}", color = WarnAmber, fontSize = 11.5.sp)
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}
