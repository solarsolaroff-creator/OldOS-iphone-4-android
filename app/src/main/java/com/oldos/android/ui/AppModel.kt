package com.oldos.android.ui

import androidx.compose.ui.graphics.Color

data class AppDef(
    val id: String,
    val label: String = id,
    val color: Color,
    val iconText: String = id.take(1),
)

object AppRegistry {
    val all = listOf(
        AppDef("Messages", color = Color(0xFF43C95B), iconText = "💬"),
        AppDef("Calendar", color = Color(0xFFF7F7F7), iconText = "31"),
        AppDef("Photos", color = Color(0xFFFFD54A), iconText = "🌻"),
        AppDef("Camera", color = Color(0xFFB0B0B0), iconText = "📷"),
        AppDef("YouTube", color = Color(0xFF6B2E1A), iconText = "TV"),
        AppDef("Stocks", color = Color(0xFF1B4D8C), iconText = "📈"),
        AppDef("Maps", color = Color(0xFFE8D9A8), iconText = "🗺"),
        AppDef("Weather", color = Color(0xFF4FA8E8), iconText = "73°"),
        AppDef("Notes", color = Color(0xFFF7E06B), iconText = "📝"),
        AppDef("iTunes", color = Color(0xFFB052D8), iconText = "♪"),
        AppDef("App Store", color = Color(0xFF2F86E8), iconText = "A"),
        AppDef("Game Center", color = Color(0xFFECE6D8), iconText = "GC"),
        AppDef("Settings", color = Color(0xFF8E8E93), iconText = "⚙"),
        AppDef("Contacts", color = Color(0xFFC9A46A), iconText = "👤"),
        AppDef("Phone", color = Color(0xFF59D86A), iconText = "☎"),
        AppDef("Mail", color = Color(0xFF4FC3F7), iconText = "✉"),
        AppDef("Safari", color = Color(0xFF4FA8E8), iconText = "🧭"),
        AppDef("iPod", color = Color(0xFFFF9F43), iconText = "♫"),
        AppDef("Clock", color = Color(0xFF1C1C1E), iconText = "🕙"),
        AppDef("Calculator", color = Color(0xFF333333), iconText = "+−"),
        AppDef("Compass", color = Color(0xFF1C1C1E), iconText = "🧭"),
        AppDef("Voice Memos", color = Color(0xFF4FA8E8), iconText = "🎙"),
    ).associateBy { it.id }

    fun get(id: String): AppDef = all[id] ?: AppDef(id, color = Color.Gray)
}

data class HomeLayoutState(
    val pages: List<List<String>> = listOf(
        listOf("Messages","Calendar","Photos","Camera","YouTube","Stocks","Maps","Weather","Notes","Settings","iTunes","App Store","Game Center","Contacts"),
        listOf("Clock","Calculator","Compass","Voice Memos")
    ),
    val dock: List<String> = listOf("Phone","Mail","Safari","iPod"),
)
