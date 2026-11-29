package com.verlyn.audio.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object VerlynColors {
    val Obsidian = Color(0xFF000000)
    val DarkZinc = Color(0xFF111318)
    val ZincRaised = Color(0xFF1C222C)
    val ElectricBlue = Color(0xFF2563EB)
    val Text = Color(0xFFF8FAFC)
    val Muted = Color(0xFF8E98A8)
}

@Composable
fun VerlynTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = VerlynColors.ElectricBlue,
            onPrimary = VerlynColors.Text,
            background = VerlynColors.Obsidian,
            onBackground = VerlynColors.Text,
            surface = VerlynColors.DarkZinc,
            onSurface = VerlynColors.Text
        ),
        content = content
    )
}
