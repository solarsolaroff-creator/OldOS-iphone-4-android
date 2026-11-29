package com.oldos.android.ui

import androidx.compose.ui.graphics.Color

data class AppDef(
    val id: String,
    val label: String = id,
    val color: Color,
    val icon: String = id.take(1),
    val darkText: Boolean = false,
)

object AppRegistry {
    val all = listOf(
        AppDef("Messages", color = Color(0xFF4CD964), icon = "💬"),
        AppDef("Calendar", color = Color(0xFFF7F7F7), icon = "29", darkText = true),
        AppDef("Photos", color = Color(0xFFFFD54A), icon = "🌻"),
        AppDef("Camera", color = Color(0xFFB7BDC6), icon = "📷"),
        AppDef("YouTube", color = Color(0xFF7A3A23), icon = "▶"),
        AppDef("Stocks", color = Color(0xFF123B75), icon = "📈"),
        AppDef("Maps", color = Color(0xFFE8D8A0), icon = "📍", darkText = true),
        AppDef("Weather", color = Color(0xFF4EA8E6), icon = "73°"),
        AppDef("Notes", color = Color(0xFFF8E16A), icon = "✎", darkText = true),
        AppDef("iTunes", color = Color(0xFFB050D8), icon = "♪"),
        AppDef("App Store", color = Color(0xFF2D84E8), icon = "A"),
        AppDef("Game Center", color = Color(0xFFE9E2D0), icon = "●", darkText = true),
        AppDef("Settings", color = Color(0xFF8E8E93), icon = "⚙"),
        AppDef("Contacts", color = Color(0xFFC79A62), icon = "☎", darkText = true),
        AppDef("Phone", color = Color(0xFF57D66A), icon = "☎"),
        AppDef("Mail", color = Color(0xFF4FC3F7), icon = "✉"),
        AppDef("Safari", color = Color(0xFF4EA8E6), icon = "◎"),
        AppDef("iPod", color = Color(0xFFFF9A3D), icon = "♫"),
        AppDef("Clock", color = Color(0xFF1C1C1E), icon = "🕙"),
        AppDef("Calculator", color = Color(0xFF333333), icon = "+"),
        AppDef("Compass", color = Color(0xFF1C1C1E), icon = "N"),
        AppDef("Voice Memos", color = Color(0xFF4EA8E6), icon = "◉"),
    ).associateBy { it.id }

    fun get(id: String): AppDef = all[id] ?: AppDef(id, color = Color(0xFF777777), icon = "?")
}

sealed class HomeNode {
    data class App(val id: String) : HomeNode()
    data class Folder(val id: String, val name: String, val apps: List<String>) : HomeNode()
}

data class HomeLayoutState(
    val pages: List<List<HomeNode>> = listOf(
        listOf(
            HomeNode.App("Messages"), HomeNode.App("Calendar"), HomeNode.App("Photos"), HomeNode.App("Camera"),
            HomeNode.App("YouTube"), HomeNode.App("Stocks"), HomeNode.App("Maps"), HomeNode.App("Weather"),
            HomeNode.App("Notes"), HomeNode.Folder("utilities", "Utilities", listOf("Clock", "Calculator", "Compass", "Voice Memos")),
            HomeNode.App("iTunes"), HomeNode.App("App Store"),
            HomeNode.App("Game Center"), HomeNode.App("Settings")
        ),
        listOf(HomeNode.App("Contacts"))
    ),
    val dock: List<String> = listOf("Phone", "Mail", "Safari", "iPod"),
)
