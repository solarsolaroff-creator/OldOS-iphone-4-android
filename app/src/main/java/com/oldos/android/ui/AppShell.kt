package com.oldos.android.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AppShell(os: OSState) {
    val appId = os.currentApp ?: "App"
    Column(Modifier.fillMaxSize().background(Color.Black)) {
        StatusBar(locked = false, light = true)
        Box(Modifier.weight(1f).fillMaxWidth()) {
            when (appId) {
                "Settings" -> SettingsApp()
                "Calculator" -> CalculatorApp()
                "Notes" -> NotesApp()
                "Clock" -> ClockApp()
                "Weather" -> WeatherApp()
                "Contacts" -> ContactsApp()
                "Calendar" -> CalendarApp()
                "Mail" -> MailApp()
                "Safari" -> SafariApp()
                "Messages" -> MessagesApp()
                else -> GenericApp(appId)
            }
        }
        HomeBar(onClick = { os.goHome() })
    }
}

@Composable
private fun IOSNavBar(title: String, right: String? = null, left: String? = null) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(Brush.verticalGradient(listOf(Color(0xFFB5C0CE), Color(0xFF6D83A1), Color(0xFF4F6B8A), Color(0xFF6E84A2))))
            .drawBehind {
                drawLine(Color(0xFFEEF2F6), Offset(0f, 0f), Offset(size.width, 0f), 1f)
                drawLine(Color(0xFF2F455E), Offset(0f, size.height), Offset(size.width, size.height), 1f)
            }
    ) {
        if (left != null) {
            NavButton(left, Modifier.align(Alignment.CenterStart).padding(start = 6.dp))
        }
        Text(
            title,
            modifier = Modifier.align(Alignment.Center).padding(horizontal = 80.dp),
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            style = TextStyle(shadow = Shadow(Color(0x99000000), Offset(0f, -1f), 1f)),
            maxLines = 1
        )
        if (right != null) {
            NavButton(right, Modifier.align(Alignment.CenterEnd).padding(end = 6.dp))
        }
    }
}

@Composable
private fun NavButton(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(30.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Brush.verticalGradient(listOf(Color(0xFF8EA1B8), Color(0xFF4F6B8A))))
            .border(1.dp, Color(0xFF344F68), RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun GroupedList(groups: List<List<String>>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(Color(0xFFD9DFE7)).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        groups.forEach { group ->
            item {
                Column(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .border(1.dp, Color(0xFFB7BFC8), RoundedCornerShape(10.dp))
                ) {
                    group.forEachIndexed { i, item ->
                        Row(
                            Modifier.fillMaxWidth().height(44.dp).padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item, fontSize = 17.sp, color = Color(0xFF111111), fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("›", color = Color(0xFF8A8A8A), fontSize = 22.sp)
                        }
                        if (i < group.lastIndex) Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFD9D9D9)))
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsApp() {
    Column(Modifier.fillMaxSize()) {
        IOSNavBar("Settings")
        GroupedList(listOf(
            listOf("Airplane Mode", "Wi-Fi", "Notifications", "Location Services"),
            listOf("Sounds", "Brightness", "Wallpaper"),
            listOf("General", "Mail, Contacts, Calendars", "Phone", "Safari", "Messages")
        ))
    }
}

@Composable
private fun NotesApp() {
    Column(Modifier.fillMaxSize().background(Color(0xFFF6F0C8))) {
        IOSNavBar("Notes", right = "+")
        Box(Modifier.fillMaxSize().padding(16.dp)) {
            Column {
                Text("Nov 29, 2026  9:41 AM", color = Color(0xFF8A7A5A), fontSize = 13.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(12.dp))
                Text("Welcome to OldOS on Android.\n\nThis is a faithful-style recreation of iOS 4, rebuilt with Jetpack Compose.", color = Color(0xFF333333), fontSize = 18.sp, lineHeight = 26.sp)
            }
        }
    }
}

@Composable
private fun WeatherApp() {
    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF1E5FA3), Color(0xFF5FA7E0), Color(0xFFB9D8F2))))) {
        IOSNavBar("Weather")
        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(30.dp))
            Text("Cupertino", color = Color.White, fontSize = 28.sp, style = TextStyle(shadow = Shadow(Color.Black.copy(0.3f), Offset(0f,1f),2f)))
            Text("Mostly Sunny", color = Color.White, fontSize = 18.sp)
            Text("73°", color = Color.White, fontSize = 96.sp, fontWeight = FontWeight.Thin)
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("Mon" to "76°", "Tue" to "74°", "Wed" to "70°", "Thu" to "72°", "Fri" to "75°", "Sat" to "77°").forEach { (d,t) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(d, color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("☀", fontSize = 20.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(t, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactsApp() {
    Column(Modifier.fillMaxSize()) {
        IOSNavBar("All Contacts", right = "+", left = "Groups")
        val contacts = listOf("John Appleseed", "Kate Bell", "Anna Haro", "Daniel Higgins Jr.", "David Taylor", "Hank M. Zakroff")
        LazyColumn(Modifier.fillMaxSize().background(Color.White)) {
            items(contacts) { c ->
                Row(Modifier.fillMaxWidth().height(44.dp).padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(c, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111111))
                }
                Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFDADADA)))
            }
        }
    }
}

@Composable
private fun CalendarApp() {
    Column(Modifier.fillMaxSize().background(Color.White)) {
        IOSNavBar("Calendar", right = "+", left = "Today")
        Box(Modifier.fillMaxWidth().height(36.dp).background(Color(0xFFE8EDF2)), contentAlignment = Alignment.Center) {
            Text("November 2026", fontWeight = FontWeight.Bold, color = Color(0xFF333333))
        }
        val days = listOf("Sun","Mon","Tue","Wed","Thu","Fri","Sat")
        Row(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
            days.forEach { Text(it, Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 11.sp, color = Color(0xFF666666)) }
        }
        val cells = (listOf(1) + (1..30).toList()) // simple offset
        Column(Modifier.padding(horizontal = 4.dp)) {
            cells.chunked(7).forEach { row ->
                Row(Modifier.fillMaxWidth()) {
                    row.forEach { d ->
                        Box(Modifier.weight(1f).height(44.dp), contentAlignment = Alignment.Center) {
                            val selected = d == 29
                            if (selected) Box(Modifier.size(32.dp).clip(RoundedCornerShape(6.dp)).background(Color(0xFF3D6EA8)))
                            Text("$d", color = if (selected) Color.White else Color(0xFF222222), fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
                        }
                    }
                    repeat(7 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun MailApp() {
    Column(Modifier.fillMaxSize()) {
        IOSNavBar("Inbox", right = "Compose")
        val mails = listOf(
            Triple("Apple", "Welcome to iPhone", "Get started with your new device..."),
            Triple("John Appleseed", "Dinner tomorrow?", "Hey, are we still on for dinner..."),
            Triple("App Store", "Your receipt", "Thank you for your purchase...")
        )
        LazyColumn(Modifier.fillMaxSize().background(Color.White)) {
            items(mails) { (from, sub, prev) ->
                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                    Text(from, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF111111))
                    Text(sub, fontSize = 15.sp, color = Color(0xFF111111))
                    Text(prev, fontSize = 14.sp, color = Color(0xFF777777))
                }
                Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFDADADA)))
            }
        }
    }
}

@Composable
private fun SafariApp() {
    Column(Modifier.fillMaxSize().background(Color(0xFFDEDEDE))) {
        Box(Modifier.fillMaxWidth().height(58.dp).background(Brush.verticalGradient(listOf(Color(0xFFCDD6DF), Color(0xFF9CAAB8)))).padding(8.dp), contentAlignment = Alignment.Center) {
            Box(Modifier.fillMaxWidth().height(36.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, Color(0xFF8A96A3), RoundedCornerShape(8.dp)), contentAlignment = Alignment.CenterStart) {
                Text("  https://google.com", color = Color(0xFF555555), fontSize = 15.sp)
            }
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Google", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = Color(0xFF555555))
                Spacer(Modifier.height(16.dp))
                Box(Modifier.fillMaxWidth(0.85f).height(40.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, Color(0xFFBBBBBB), RoundedCornerShape(6.dp)))
            }
        }
    }
}

@Composable
private fun MessagesApp() {
    Column(Modifier.fillMaxSize().background(Color(0xFFDCE4EE))) {
        IOSNavBar("Messages", right = "Compose")
        LazyColumn(Modifier.weight(1f).padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { Bubble("Hey! Welcome to OldOS on Android.", false) }
            item { Bubble("This looks like iOS 4!", true) }
            item { Bubble("That's the idea - rebuilt in Jetpack Compose.", false) }
        }
        Box(Modifier.fillMaxWidth().height(44.dp).background(Brush.verticalGradient(listOf(Color(0xFFD6DCE3), Color(0xFFB7C0CA)))).padding(6.dp)) {
            Box(Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp)).background(Color.White).border(1.dp, Color(0xFF999999), RoundedCornerShape(16.dp)))
        }
    }
}

@Composable
private fun Bubble(text: String, mine: Boolean) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) {
        Box(
            Modifier.widthIn(max = 260.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (mine) Brush.verticalGradient(listOf(Color(0xFFB6E15A), Color(0xFF6FBF2E))) else Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE8E8E8))))
                .border(1.dp, if (mine) Color(0xFF5A9A24) else Color(0xFFBBBBBB), RoundedCornerShape(16.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Text(text, color = Color(0xFF111111), fontSize = 16.sp)
        }
    }
}

@Composable
private fun ClockApp() {
    Column(Modifier.fillMaxSize().background(Color.Black)) {
        IOSNavBar("World Clock", right = "+", left = "Edit")
        listOf("Cupertino" to "9:41 AM", "New York" to "12:41 PM", "London" to "5:41 PM", "Tokyo" to "1:41 AM").forEach { (city, time) ->
            Row(Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(city, color = Color.White, fontSize = 24.sp, modifier = Modifier.weight(1f))
                Text(time, color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Light)
            }
            Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFF333333)))
        }
        Spacer(Modifier.weight(1f))
        BottomTabs(listOf("World Clock", "Alarm", "Stopwatch", "Timer"), 0)
    }
}

@Composable
private fun CalculatorApp() {
    Column(Modifier.fillMaxSize().background(Color(0xFF202020))) {
        Box(Modifier.fillMaxWidth().height(120.dp).background(Brush.verticalGradient(listOf(Color(0xFFD7E0C8), Color(0xFFB8C4A0)))).padding(12.dp), contentAlignment = Alignment.BottomEnd) {
            Text("0", fontSize = 64.sp, color = Color(0xFF1A1A1A), fontWeight = FontWeight.Light)
        }
        val rows = listOf(
            listOf("C","+/-","÷","×"),
            listOf("7","8","9","−"),
            listOf("4","5","6","+"),
            listOf("1","2","3","="),
            listOf("0",".")
        )
        Column(Modifier.fillMaxSize().padding(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            rows.forEachIndexed { ri, row ->
                Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    row.forEach { key ->
                        val op = key in listOf("÷","×","−","+","=")
                        val wide = key == "0"
                        Box(
                            Modifier.weight(if (wide) 2.2f else 1f).fillMaxHeight()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (op) Brush.verticalGradient(listOf(Color(0xFFF5A23A), Color(0xFFD97A10))) else Brush.verticalGradient(listOf(Color(0xFFF0F0F0), Color(0xFFCFCFCF))))
                                .border(1.dp, Color(0xFF555555), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(key, fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = if (op) Color.White else Color(0xFF222222))
                        }
                    }
                    if (row.size == 2) Spacer(Modifier.weight(1f)) // for last row alignment
                }
            }
        }
    }
}

@Composable
private fun BottomTabs(tabs: List<String>, selected: Int) {
    Row(Modifier.fillMaxWidth().height(50.dp).background(Brush.verticalGradient(listOf(Color(0xFF2A2A2A), Color(0xFF111111))))) {
        tabs.forEachIndexed { i, t ->
            Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) {
                Text(t, color = if (i == selected) Color.White else Color(0xFF888888), fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun GenericApp(name: String) {
    Column(Modifier.fillMaxSize().background(Color(0xFFEFEFF4))) {
        IOSNavBar(name)
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val app = AppRegistry.get(name)
                Box(
                    Modifier.size(90.dp).clip(RoundedCornerShape(20.dp))
                        .background(Brush.verticalGradient(listOf(app.color, darken(app.color, 0.25f)))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(app.iconText, fontSize = 34.sp, color = Color.White)
                }
                Spacer(Modifier.height(16.dp))
                Text(name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF333333))
                Spacer(Modifier.height(8.dp))
                Text("This app is being recreated for Android.", color = Color(0xFF777777), fontSize = 15.sp)
            }
        }
    }
}

private fun darken(color: Color, amount: Float): Color = Color(
    red = (color.red * (1 - amount)).coerceIn(0f, 1f),
    green = (color.green * (1 - amount)).coerceIn(0f, 1f),
    blue = (color.blue * (1 - amount)).coerceIn(0f, 1f),
    alpha = color.alpha
)
