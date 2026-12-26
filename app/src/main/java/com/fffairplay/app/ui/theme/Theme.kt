package com.fffairplay.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BgDark = Color(0xFF0F172A)
val CardDark = Color(0xFF1E293B)
val CardElevated = Color(0xFF283548)
val FlameOrange = Color(0xFFF97316)
val SafeGreen = Color(0xFF22C55E)
val WarnAmber = Color(0xFFF59E0B)
val DangerRed = Color(0xFFEF4444)
val InfoBlue = Color(0xFF38BDF8)
val TextMain = Color(0xFFF8FAFC)
val TextMuted = Color(0xFF94A3B8)

private val FairPlayColors = darkColorScheme(
    primary = FlameOrange,
    onPrimary = Color(0xFF1A0D02),
    secondary = SafeGreen,
    background = BgDark,
    onBackground = TextMain,
    surface = CardDark,
    onSurface = TextMain,
    surfaceVariant = CardElevated,
    onSurfaceVariant = TextMuted,
    error = DangerRed
)

@Composable
fun FairPlayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FairPlayColors,
        content = content
    )
}
