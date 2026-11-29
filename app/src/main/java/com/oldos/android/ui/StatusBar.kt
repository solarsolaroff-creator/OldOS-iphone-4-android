package com.oldos.android.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun StatusBar(locked: Boolean, light: Boolean = false) {
    var now by remember { mutableStateOf(Date()) }
    LaunchedEffect(Unit) {
        while (true) {
            now = Date()
            delay(1000)
        }
    }
    val fmt = remember { SimpleDateFormat("h:mm a", Locale.US) }
    val textColor = if (light) Color(0xFF3A3A3A) else Color(0xFFD8D8D8)
    val bg = if (light) {
        Brush.verticalGradient(listOf(Color(0xFFF2F6F8), Color(0xFFB9C2C8)))
    } else {
        Brush.verticalGradient(listOf(Color(0xCC000000), Color(0x99000000)))
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(24.dp)
            .background(bg)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Carrier", color = textColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            if (locked) {
                Text("🔒", fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.weight(1f))
            } else {
                Text(fmt.format(now).uppercase(Locale.US), color = textColor, fontSize = 12.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(1f))
            }
            Text("100%", color = textColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End, modifier = Modifier.weight(1f))
        }
    }
}
