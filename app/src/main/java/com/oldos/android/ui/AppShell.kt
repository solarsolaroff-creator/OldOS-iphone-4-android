package com.oldos.android.ui

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import android.net.Uri
import android.provider.OpenableColumns
import android.widget.Toast
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.viewinterop.AndroidView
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
                "Phone" -> PhoneApp()
                "iPod" -> IPodApp()
                "Photos" -> PhotosApp()
                "Camera" -> CameraApp()
                "Maps" -> MapsApp()
                "Stocks" -> StocksApp()
                "App Store" -> AppStoreApp()
                "iTunes" -> ITunesApp()
                "Game Center" -> GameCenterApp()
                "Compass" -> CompassApp()
                "Voice Memos" -> VoiceMemosApp()
                "YouTube" -> YouTubeApp()
                "Android Apps" -> AndroidAppsScreen()
                "IPA Import" -> IPAImportScreen()
                else -> when {
                    appId.startsWith("andapp:") -> SimulatedAndroidApp(appId.substringAfter("|", appId.removePrefix("andapp:")))
                    else -> GenericApp(appId)
                }
            }
        }
        HomeBar(onClick = { os.goHome() }, onLongClick = { os.toggleMultitasking() })
    }
}

@Composable
private fun IOSNavBar(title: String, right: String? = null, left: String? = null) {
    Box(
        Modifier.fillMaxWidth().height(44.dp)
            .background(Brush.verticalGradient(listOf(Color(0xFFB5C0CE), Color(0xFF6D83A1), Color(0xFF4F6B8A), Color(0xFF6E84A2))))
    ) {
        if (left != null) NavButton(left, Modifier.align(Alignment.CenterStart).padding(start = 6.dp))
        Text(title, modifier = Modifier.align(Alignment.Center).padding(horizontal = 80.dp), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, style = TextStyle(shadow = Shadow(Color(0x99000000), Offset(0f, -1f), 1f)), maxLines = 1)
        if (right != null) NavButton(right, Modifier.align(Alignment.CenterEnd).padding(end = 6.dp))
    }
}

@Composable
private fun NavButton(text: String, modifier: Modifier = Modifier) {
    Box(modifier.height(30.dp).clip(RoundedCornerShape(6.dp)).background(Brush.verticalGradient(listOf(Color(0xFF8EA1B8), Color(0xFF4F6B8A)))).border(1.dp, Color(0xFF344F68), RoundedCornerShape(6.dp)).padding(horizontal = 10.dp), contentAlignment = Alignment.Center) {
        Text(text, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun GroupedList(groups: List<List<Pair<String, String?>>>, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize().background(Color(0xFFD9DFE7)).padding(12.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        groups.forEach { group ->
            item {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White).border(1.dp, Color(0xFFB7BFC8), RoundedCornerShape(10.dp))) {
                    group.forEachIndexed { i, (title, value) ->
                        Row(Modifier.fillMaxWidth().height(44.dp).padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(title, fontSize = 17.sp, color = Color(0xFF111111), fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            if (value != null) Text(value, fontSize = 15.sp, color = Color(0xFF4F6B8A))
                            Text(" ›", color = Color(0xFF8A8A8A), fontSize = 20.sp)
                        }
                        if (i < group.lastIndex) Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFD9D9D9)))
                    }
                }
            }
        }
    }
}

@Composable private fun SettingsApp() { Column(Modifier.fillMaxSize()) { IOSNavBar("Settings"); GroupedList(listOf(
    listOf("Airplane Mode" to null, "Wi-Fi" to "On", "Notifications" to "On", "Location Services" to "On"),
    listOf("Sounds" to null, "Brightness" to null, "Wallpaper" to null),
    listOf("General" to null, "Mail, Contacts, Calendars" to null, "Phone" to null, "Safari" to null, "Messages" to null, "iPod" to null, "Photos" to null, "Store" to null)
)) } }

@Composable private fun NotesApp() { Column(Modifier.fillMaxSize().background(Color(0xFFF6F0C8))) { IOSNavBar("Notes", right = "+", left = "Notes"); Column(Modifier.fillMaxSize().padding(16.dp)) { Text("Nov 29, 2026  9:41 AM", color = Color(0xFF8A7A5A), fontSize = 13.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()); Spacer(Modifier.height(12.dp)); Text("OldOS on Android\n\nFaithful-style iOS 4 recreation built with Jetpack Compose.\n\n• Lock Screen\n• Home Screen\n• Folders\n• iOS 4 styled apps", color = Color(0xFF333333), fontSize = 18.sp, lineHeight = 26.sp) } } }

@Composable private fun WeatherApp() { Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF1E5FA3), Color(0xFF5FA7E0), Color(0xFFB9D8F2))))) { IOSNavBar("Weather", right = "°F/°C"); Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) { Spacer(Modifier.height(24.dp)); Text("Cupertino", color = Color.White, fontSize = 30.sp); Text("Mostly Sunny", color = Color.White, fontSize = 18.sp); Text("73°", color = Color.White, fontSize = 96.sp, fontWeight = FontWeight.Thin); Text("H: 76°  L: 58°", color = Color.White, fontSize = 18.sp); Spacer(Modifier.height(20.dp)); Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) { listOf("Mon" to "76°", "Tue" to "74°", "Wed" to "70°", "Thu" to "72°", "Fri" to "75°", "Sat" to "77°").forEach { (d,t)-> Column(horizontalAlignment = Alignment.CenterHorizontally){ Text(d, color=Color.White, fontWeight=FontWeight.Bold); Spacer(Modifier.height(8.dp)); Text("☀", fontSize=20.sp); Spacer(Modifier.height(8.dp)); Text(t,color=Color.White)} } } } } }

@Composable private fun ContactsApp() { Column(Modifier.fillMaxSize()) { IOSNavBar("All Contacts", right = "+", left = "Groups"); LazyColumn(Modifier.fillMaxSize().background(Color.White)) { items(listOf("John Appleseed","Kate Bell","Anna Haro","Daniel Higgins Jr.","David Taylor","Hank M. Zakroff")) { c -> Row(Modifier.fillMaxWidth().height(44.dp).padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) { Text(c, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111111)) }; Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFDADADA))) } } } }

@Composable private fun CalendarApp() { Column(Modifier.fillMaxSize().background(Color.White)) { IOSNavBar("Calendar", right = "+", left = "Today"); Box(Modifier.fillMaxWidth().height(36.dp).background(Color(0xFFE8EDF2)), contentAlignment = Alignment.Center) { Text("November 2026", fontWeight = FontWeight.Bold, color = Color(0xFF333333)) }; Row(Modifier.fillMaxWidth().padding(vertical = 6.dp)) { listOf("Sun","Mon","Tue","Wed","Thu","Fri","Sat").forEach { Text(it, Modifier.weight(1f), textAlign = TextAlign.Center, fontSize = 11.sp, color = Color(0xFF666666)) } }; val cells = listOf(null) + (1..30).map { it as Int? }; Column(Modifier.padding(horizontal = 4.dp)) { cells.chunked(7).forEach { row -> Row(Modifier.fillMaxWidth()) { row.forEach { d -> Box(Modifier.weight(1f).height(44.dp), contentAlignment = Alignment.Center) { if (d != null) { val sel = d == 29; if (sel) Box(Modifier.size(32.dp).clip(RoundedCornerShape(6.dp)).background(Color(0xFF3D6EA8))); Text("$d", color = if (sel) Color.White else Color(0xFF222222), fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal) } } }; repeat(7-row.size){ Spacer(Modifier.weight(1f)) } } } } } }

@Composable private fun MailApp() { Column(Modifier.fillMaxSize()) { IOSNavBar("Inbox", right = "Edit"); LazyColumn(Modifier.fillMaxSize().background(Color.White)) { items(listOf(Triple("Apple","Welcome to iPhone","Get started with your new device..."), Triple("John Appleseed","Dinner tomorrow?","Hey, are we still on for dinner..."), Triple("App Store","Your receipt","Thank you for your purchase..."))) { (f,s,p)-> Column(Modifier.fillMaxWidth().padding(14.dp)) { Text(f, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF111111)); Text(s, fontSize=15.sp, color=Color(0xFF111111)); Text(p, fontSize=14.sp, color=Color(0xFF777777)) }; Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFDADADA))) } } } }

@Composable
private fun SafariApp() {
    var urlInput by remember { mutableStateOf("https://www.google.com") }
    var currentUrl by remember { mutableStateOf("https://www.google.com") }
    var webView by remember { mutableStateOf<WebView?>(null) }
    var canGoBack by remember { mutableStateOf(false) }

    BackHandler(enabled = canGoBack) { webView?.goBack() }

    Column(Modifier.fillMaxSize().background(Color(0xFFDEDEDE))) {
        Column(Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color(0xFFCDD6DF), Color(0xFF9CAAB8)))).padding(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                SmallNavBtn("◀") { webView?.takeIf { it.canGoBack() }?.goBack() }
                SmallNavBtn("▶") { webView?.takeIf { it.canGoForward() }?.goForward() }
                SmallNavBtn("↻") { webView?.reload() }
                Box(Modifier.weight(1f).height(34.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, Color(0xFF8A96A3), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp), contentAlignment = Alignment.CenterStart) {
                    BasicTextField(
                        value = urlInput,
                        onValueChange = { urlInput = it },
                        singleLine = true,
                        textStyle = TextStyle(color = Color(0xFF333333), fontSize = 14.sp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                        keyboardActions = KeyboardActions(onGo = {
                            val target = if (urlInput.startsWith("http://") || urlInput.startsWith("https://")) urlInput else "https://${urlInput}"
                            currentUrl = target
                            webView?.loadUrl(target)
                        }),
                        cursorBrush = SolidColor(Color(0xFF333333)),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                SmallNavBtn("Go") {
                    val target = if (urlInput.startsWith("http://") || urlInput.startsWith("https://")) urlInput else "https://${urlInput}"
                    currentUrl = target
                    webView?.loadUrl(target)
                }
            }
        }
        AndroidView(
            factory = { ctx ->
                WebView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, url: String?) {
                            if (url != null) urlInput = url
                            canGoBack = view?.canGoBack() == true
                        }
                    }
                    webChromeClient = WebChromeClient()
                    loadUrl(currentUrl)
                    webView = this
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun SmallNavBtn(text: String, onClick: () -> Unit) {
    Box(
        Modifier.height(30.dp).clip(RoundedCornerShape(6.dp)).background(Brush.verticalGradient(listOf(Color(0xFFF2F2F2), Color(0xFFC8CDD2))))
            .border(1.dp, Color(0xFF8A96A3), RoundedCornerShape(6.dp)).clickable { onClick() }.padding(horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) { Text(text, fontSize = 13.sp, color = Color(0xFF333333), fontWeight = FontWeight.Bold) }
}

@Composable private fun MessagesApp() { Column(Modifier.fillMaxSize().background(Color(0xFFDCE4EE))) { IOSNavBar("Messages", right = "Compose"); LazyColumn(Modifier.weight(1f).padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { item { Bubble("Hey! Welcome to OldOS on Android.", false) }; item { Bubble("This looks like iOS 4!", true) }; item { Bubble("That's the idea - rebuilt in Jetpack Compose.", false) } }; Box(Modifier.fillMaxWidth().height(44.dp).background(Brush.verticalGradient(listOf(Color(0xFFD6DCE3), Color(0xFFB7C0CA)))).padding(6.dp)) { Box(Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp)).background(Color.White).border(1.dp, Color(0xFF999999), RoundedCornerShape(16.dp))) } } }

@Composable private fun Bubble(text: String, mine: Boolean) { Row(Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) { Box(Modifier.widthIn(max = 260.dp).clip(RoundedCornerShape(16.dp)).background(if (mine) Brush.verticalGradient(listOf(Color(0xFFB6E15A), Color(0xFF6FBF2E))) else Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE8E8E8)))).border(1.dp, if (mine) Color(0xFF5A9A24) else Color(0xFFBBBBBB), RoundedCornerShape(16.dp)).padding(horizontal = 12.dp, vertical = 8.dp)) { Text(text, color = Color(0xFF111111), fontSize = 16.sp) } } }

@Composable private fun PhoneApp() { Column(Modifier.fillMaxSize().background(Color(0xFFE6E6E6))) { IOSNavBar("Phone"); Spacer(Modifier.height(20.dp)); Text("1 (555) 012-3456", Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontSize = 30.sp, color = Color(0xFF333333)); Spacer(Modifier.height(20.dp)); val keys = listOf("1","2","3","4","5","6","7","8","9","*","0","#"); Column(Modifier.padding(horizontal = 28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) { keys.chunked(3).forEach { row -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) { row.forEach { k -> Box(Modifier.size(72.dp).clip(CircleShape).background(Brush.verticalGradient(listOf(Color.White, Color(0xFFDCDCDC)))).border(1.dp, Color(0xFF999999), CircleShape), contentAlignment = Alignment.Center) { Text(k, fontSize = 30.sp, color = Color(0xFF222222), fontWeight = FontWeight.Normal) } } } } }; Spacer(Modifier.height(16.dp)); Box(Modifier.align(Alignment.CenterHorizontally).width(180.dp).height(52.dp).clip(RoundedCornerShape(12.dp)).background(Brush.verticalGradient(listOf(Color(0xFF79D95E), Color(0xFF3FAF2A)))).border(1.dp, Color(0xFF2D7A1E), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text("Call", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold) } } }

@Composable private fun IPodApp() { Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFB8C2CC), Color(0xFF7E8995))))) { IOSNavBar("iPod"); LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) { items(listOf("Playlists","Artists","Songs","Albums","More...")) { item -> Row(Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, Color(0xFF9AA5AF), RoundedCornerShape(8.dp)).padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) { Text(item, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF222222), modifier = Modifier.weight(1f)); Text("›", fontSize = 22.sp, color = Color(0xFF888888)) } } } } }

@Composable private fun PhotosApp() { Column(Modifier.fillMaxSize().background(Color.White)) { IOSNavBar("Photos"); Column(Modifier.fillMaxSize().padding(12.dp)) { Text("Camera Roll", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF333333)); Spacer(Modifier.height(8.dp)); val colors = listOf(Color(0xFF6AB7FF), Color(0xFFFFB74D), Color(0xFF81C784), Color(0xFFE57373), Color(0xFFBA68C8), Color(0xFFFFF176), Color(0xFF4DD0E1), Color(0xFFA1887F), Color(0xFF90A4AE)); Column(verticalArrangement = Arrangement.spacedBy(4.dp)) { colors.chunked(4).forEach { row -> Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) { row.forEach { c -> Box(Modifier.weight(1f).aspectRatio(1f).background(c)) }; repeat(4-row.size){ Spacer(Modifier.weight(1f).aspectRatio(1f)) } } } } } } }

@Composable private fun CameraApp() { Box(Modifier.fillMaxSize().background(Color(0xFF1A1A1A)), contentAlignment = Alignment.Center) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(180.dp).clip(RoundedCornerShape(20.dp)).background(Color(0xFF333333)).border(2.dp, Color(0xFF777777), RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) { Text("📷", fontSize = 56.sp) }; Spacer(Modifier.height(16.dp)); Text("Camera", color = Color.White, fontSize = 24.sp); Text("Preview placeholder", color = Color(0xFFAAAAAA)) } } }

@Composable private fun MapsApp() { Column(Modifier.fillMaxSize()) { IOSNavBar("Maps", left = "Search", right = "Directions"); Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFDDE8C8), Color(0xFFBFD4A3), Color(0xFFE8D9B0))))) { Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) { Text("📍", fontSize = 48.sp); Text("Cupertino", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF334422)); Text("Map view placeholder", color = Color(0xFF556644)) } } } }

@Composable private fun StocksApp() { Column(Modifier.fillMaxSize().background(Color.Black)) { IOSNavBar("Stocks"); val stocks = listOf(Triple("AAPL","182.63","+1.24"), Triple("GOOG","141.80","-0.56"), Triple("MSFT","415.10","+2.31"), Triple("^DJI","39,131.53","+125.69")); LazyColumn(Modifier.fillMaxSize()) { items(stocks) { (s,p,c)-> val up = c.startsWith("+"); Row(Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) { Text(s, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f)); Text(p, color = Color.White, fontSize = 20.sp); Spacer(Modifier.width(10.dp)); Box(Modifier.width(72.dp).height(30.dp).clip(RoundedCornerShape(6.dp)).background(if (up) Color(0xFF3FAF2A) else Color(0xFFD64545)), contentAlignment = Alignment.Center) { Text(c, color = Color.White, fontWeight = FontWeight.Bold) } }; Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFF333333))) } } } }

@Composable private fun AppStoreApp() { Column(Modifier.fillMaxSize().background(Color(0xFFEFEFF4))) { IOSNavBar("App Store"); LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) { item { Text("Featured", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF333333)) }; items(listOf("OldOS Tools","Retro Games","Classic Weather")) { name -> Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White).border(1.dp, Color(0xFFCCCCCC), RoundedCornerShape(10.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF4EA8E6)), contentAlignment = Alignment.Center){ Text("A", color = Color.White, fontWeight = FontWeight.Bold)}; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(name, fontWeight = FontWeight.Bold, fontSize = 17.sp); Text("Free", color = Color(0xFF777777)) }; NavButton("GET") } } } } }

@Composable private fun ITunesApp() { Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF4A245F), Color(0xFF1D1028))))) { IOSNavBar("iTunes"); Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Text("♪", fontSize = 72.sp, color = Color.White); Text("iTunes Store", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold); Text("Music, movies, and more", color = Color(0xFFD7BEE4), fontSize = 16.sp) } } }

@Composable private fun GameCenterApp() { Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF4D6A2E), Color(0xFF2F421B))))) { IOSNavBar("Game Center"); Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Box(Modifier.size(120.dp).clip(RoundedCornerShape(28.dp)).background(Color(0xFFE9E2D0)), contentAlignment = Alignment.Center) { Text("GC", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color(0xFF5A6A3A)) }; Spacer(Modifier.height(16.dp)); Text("Game Center", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold); Text("Games. Friends. Fun.", color = Color(0xFFDDE8C8)) } } }

@Composable private fun CompassApp() { Box(Modifier.fillMaxSize().background(Color.Black)) { Column(Modifier.fillMaxSize()) { IOSNavBar("Compass"); Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Box(Modifier.size(260.dp).clip(CircleShape).border(2.dp, Color(0xFFCCCCCC), CircleShape), contentAlignment = Alignment.Center) { Text("N\nW   E\nS", color = Color.White, textAlign = TextAlign.Center, fontSize = 28.sp, lineHeight = 44.sp) }; Text("↑", color = Color.Red, fontSize = 44.sp, modifier = Modifier.align(Alignment.Center).offset(y=(-90).dp)) } } } }

@Composable private fun VoiceMemosApp() { Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF2B5D8F), Color(0xFF1A3550))))) { IOSNavBar("Voice Memos"); Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(160.dp).clip(CircleShape).background(Color(0x44FFFFFF)).border(2.dp, Color.White, CircleShape), contentAlignment = Alignment.Center) { Box(Modifier.size(52.dp).clip(CircleShape).background(Color.Red)) }; Spacer(Modifier.height(16.dp)); Text("00:00.00", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Light) } } } }

@Composable
private fun YouTubeApp() {
    var webView by remember { mutableStateOf<WebView?>(null) }
    var canGoBack by remember { mutableStateOf(false) }
    val home = "https://piped.video"

    BackHandler(enabled = canGoBack) { webView?.goBack() }

    Column(Modifier.fillMaxSize().background(Color.Black)) {
        IOSNavBar("YouTube")
        Row(Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color(0xFF444444), Color(0xFF222222)))).padding(6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            SmallNavBtn("◀") { webView?.takeIf { it.canGoBack() }?.goBack() }
            SmallNavBtn("▶") { webView?.takeIf { it.canGoForward() }?.goForward() }
            SmallNavBtn("Home") { webView?.loadUrl(home) }
            Spacer(Modifier.weight(1f))
            Text("Piped", color = Color(0xFFCCCCCC), fontSize = 12.sp)
        }
        AndroidView(
            factory = { ctx ->
                WebView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.mediaPlaybackRequiresUserGesture = false
                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, url: String?) { canGoBack = view?.canGoBack() == true }
                    }
                    webChromeClient = WebChromeClient()
                    loadUrl(home)
                    webView = this
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable private fun ClockApp() { Column(Modifier.fillMaxSize().background(Color.Black)) { IOSNavBar("World Clock", right = "+", left = "Edit"); listOf("Cupertino" to "9:41 AM","New York" to "12:41 PM","London" to "5:41 PM","Tokyo" to "1:41 AM").forEach { (city,time)-> Row(Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) { Text(city, color = Color.White, fontSize = 24.sp, modifier = Modifier.weight(1f)); Text(time, color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Light) }; Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFF333333))) }; Spacer(Modifier.weight(1f)); BottomTabs(listOf("World Clock","Alarm","Stopwatch","Timer"), 0) } }

@Composable private fun CalculatorApp() { Column(Modifier.fillMaxSize().background(Color(0xFF202020))) { Box(Modifier.fillMaxWidth().height(120.dp).background(Brush.verticalGradient(listOf(Color(0xFFD7E0C8), Color(0xFFB8C4A0)))).padding(12.dp), contentAlignment = Alignment.BottomEnd) { Text("0", fontSize = 64.sp, color = Color(0xFF1A1A1A), fontWeight = FontWeight.Light) }; val rows = listOf(listOf("C","+/-","÷","×"), listOf("7","8","9","−"), listOf("4","5","6","+"), listOf("1","2","3","="), listOf("0",".")); Column(Modifier.fillMaxSize().padding(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { rows.forEach { row -> Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) { row.forEach { key -> val op = key in listOf("÷","×","−","+","="); val wide = key == "0"; Box(Modifier.weight(if (wide) 2.2f else 1f).fillMaxHeight().clip(RoundedCornerShape(8.dp)).background(if (op) Brush.verticalGradient(listOf(Color(0xFFF5A23A), Color(0xFFD97A10))) else Brush.verticalGradient(listOf(Color(0xFFF0F0F0), Color(0xFFCFCFCF)))).border(1.dp, Color(0xFF555555), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) { Text(key, fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = if (op) Color.White else Color(0xFF222222)) } }; if (row.size == 2) Spacer(Modifier.weight(0.8f)) } } } } }

@Composable private fun BottomTabs(tabs: List<String>, selected: Int) { Row(Modifier.fillMaxWidth().height(50.dp).background(Brush.verticalGradient(listOf(Color(0xFF2A2A2A), Color(0xFF111111))))) { tabs.forEachIndexed { i, t -> Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.Center) { Text(t, color = if (i == selected) Color.White else Color(0xFF888888), fontSize = 10.sp, textAlign = TextAlign.Center) } } } }

@Composable private fun GenericApp(name: String) { Column(Modifier.fillMaxSize().background(Color(0xFFEFEFF4))) { IOSNavBar(name); Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Column(horizontalAlignment = Alignment.CenterHorizontally) { val app = AppRegistry.get(name); if (app.drawable != null) { Image(painter = painterResource(app.drawable), contentDescription = app.label, modifier = Modifier.size(90.dp).clip(RoundedCornerShape(20.dp)), contentScale = ContentScale.Crop) } else { Box(Modifier.size(90.dp).clip(RoundedCornerShape(20.dp)).background(Brush.verticalGradient(listOf(app.color, darken(app.color, 0.25f)))), contentAlignment = Alignment.Center) { Text(app.icon, fontSize = 34.sp, color = if (app.darkText) Color(0xFF333333) else Color.White) } }; Spacer(Modifier.height(16.dp)); Text(name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF333333)); Spacer(Modifier.height(8.dp)); Text("iOS 4-style app screen", color = Color(0xFF777777), fontSize = 15.sp) } } } }

private data class AndroidAppInfo(val label: String, val packageName: String, val icon: Drawable)

@Composable
private fun AndroidAppsScreen() {
    val context = LocalContext.current
    val pm = context.packageManager
    val apps = remember {
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        pm.queryIntentActivities(intent, 0)
            .mapNotNull { ri ->
                val pkg = ri.activityInfo?.packageName ?: return@mapNotNull null
                val label = ri.loadLabel(pm)?.toString() ?: pkg
                val icon = ri.loadIcon(pm)
                AndroidAppInfo(label, pkg, icon)
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase() }
    }

    Column(Modifier.fillMaxSize().background(Color(0xFFD9DFE7))) {
        IOSNavBar("Android Apps")
        LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(apps) { app ->
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White)
                        .border(1.dp, Color(0xFFB7BFC8), RoundedCornerShape(10.dp))
                        .clickable {
                            AndroidAppStore.add(context, ImportedAndroidApp(app.label, app.packageName))
                            Toast.makeText(context, "${app.label} добавлен на рабочий стол OldOS", Toast.LENGTH_SHORT).show()
                        }
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val bmp = remember(app.packageName) { app.icon.toBitmapSafe(96, 96) }
                    Image(bitmap = bmp.asImageBitmap(), contentDescription = app.label, modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)))
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(app.label, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF111111))
                        Text(app.packageName, fontSize = 11.sp, color = Color(0xFF777777), maxLines = 1)
                    }
                    Text("Добавить", color = Color(0xFF4F6B8A), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private fun Drawable.toBitmapSafe(w: Int, h: Int): Bitmap {
    if (this is android.graphics.drawable.BitmapDrawable && bitmap != null) return bitmap
    val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bmp)
    setBounds(0, 0, canvas.width, canvas.height)
    draw(canvas)
    return bmp
}

private fun installBundledTouchHLE(context: android.content.Context) {
    try {
        val outFile = java.io.File(context.cacheDir, "touchhle.apk")
        context.assets.open("touchhle.apk").use { input -> outFile.outputStream().use { output -> input.copyTo(output) } }
        val uri = androidx.core.content.FileProvider.getUriForFile(context, context.packageName + ".fileprovider", outFile)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Не удалось установить встроенный touchHLE: ${e.message}", Toast.LENGTH_LONG).show()
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/touchHLE/touchHLE/releases/latest")))
    }
}

@Composable
private fun IPAImportScreen() {
    val context = LocalContext.current
    val ipaVersion = IpaStore.version.intValue
    val ipaDir = remember { java.io.File(context.getExternalFilesDir(null), "ipas").apply { mkdirs() } }
    val imported = remember(ipaVersion) { IpaStore.load(context) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) {
            val name = queryDisplayName(context, uri) ?: "imported.ipa"
            val dest = java.io.File(ipaDir, name)
            runCatching {
                context.contentResolver.openInputStream(uri)?.use { input ->
                    dest.outputStream().use { output -> input.copyTo(output) }
                }
                val appName = name.substringBeforeLast('.')
                IpaStore.add(context, ImportedIpa(appName, dest.absolutePath))
                Toast.makeText(context, "IPA добавлен на рабочий стол: $appName", Toast.LENGTH_SHORT).show()
            }.onFailure {
                Toast.makeText(context, "Ошибка импорта: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Column(Modifier.fillMaxSize().background(Color(0xFFD9DFE7))) {
        IOSNavBar("IPA Import")
        LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White).border(1.dp, Color(0xFFB7BFC8), RoundedCornerShape(10.dp)).padding(14.dp)) {
                    Text("Добавить IPA на рабочий стол", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF111111))
                    Spacer(Modifier.height(8.dp))
                    Text("Выбери .ipa файл — он появится на домашнем экране OldOS как иконка.", fontSize = 14.sp, color = Color(0xFF444444))
                    Spacer(Modifier.height(10.dp))
                    Box(
                        Modifier.clip(RoundedCornerShape(8.dp)).background(Brush.verticalGradient(listOf(Color(0xFF6D83A1), Color(0xFF4F6B8A)))).clickable { picker.launch(arrayOf("*/*")) }.padding(horizontal = 14.dp, vertical = 10.dp)
                    ) { Text("Выбрать IPA", color = Color.White, fontWeight = FontWeight.Bold) }
                    Spacer(Modifier.height(8.dp))
                    Text("Для запуска старых iOS 4 игр нужен touchHLE (HLE/эмулятор, ограниченная совместимость). Нативно IPA на Android не запускаются.", fontSize = 12.sp, color = Color(0xFF777777))
                    Spacer(Modifier.height(10.dp))
                    val touchhleInstalled = remember { listOf("org.touchhle.android", "com.touchhle.android").any { context.packageManager.getLaunchIntentForPackage(it) != null } }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(Modifier.clip(RoundedCornerShape(8.dp)).background(Brush.verticalGradient(listOf(Color(0xFF6D83A1), Color(0xFF4F6B8A)))).clickable {
                            val pkgs = listOf("org.touchhle.android", "com.touchhle.android")
                            val intent = pkgs.firstNotNullOfOrNull { context.packageManager.getLaunchIntentForPackage(it) }
                            if (intent != null) context.startActivity(intent)
                            else installBundledTouchHLE(context)
                        }.padding(horizontal = 14.dp, vertical = 10.dp)) {
                            Text(if (touchhleInstalled) "Открыть touchHLE" else "Установить touchHLE", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            if (imported.isEmpty()) {
                item { Text("Импортированных IPA пока нет.", color = Color(0xFF555555), modifier = Modifier.padding(8.dp)) }
            } else {
                items(imported) { ipa ->
                    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White).border(1.dp, Color(0xFFB7BFC8), RoundedCornerShape(10.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("📦", fontSize = 24.sp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(ipa.name, fontWeight = FontWeight.Bold, color = Color(0xFF111111))
                            Text(ipa.path, fontSize = 11.sp, color = Color(0xFF777777), maxLines = 1)
                        }
                        Text("На рабочем столе", fontSize = 12.sp, color = Color(0xFF4F6B8A))
                    }
                }
            }
        }
    }
}

private fun queryDisplayName(context: android.content.Context, uri: Uri): String? {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
        val idx = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (c.moveToFirst() && idx >= 0) return c.getString(idx)
    }
    return uri.lastPathSegment?.substringAfterLast('/')
}

@Composable
private fun SimulatedAndroidApp(name: String) {
    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFE8EEF5), Color(0xFFC9D4E0))))) {
        IOSNavBar(name)
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Box(Modifier.size(90.dp).clip(RoundedCornerShape(20.dp)).background(Color(0xFF7AC943)), contentAlignment = Alignment.Center) { Text("A", color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold) }
                Spacer(Modifier.height(16.dp))
                Text(name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF333333), textAlign = TextAlign.Center)
                Spacer(Modifier.height(10.dp))
                Text("Симулированное приложение внутри OldOS.", fontSize = 16.sp, color = Color(0xFF555555), textAlign = TextAlign.Center)
                Spacer(Modifier.height(6.dp))
                Text("Реальное Android-приложение не запускается на устройстве — это внутренняя оболочка OldOS.", fontSize = 13.sp, color = Color(0xFF777777), textAlign = TextAlign.Center)
            }
        }
    }
}

private fun darken(color: Color, amount: Float): Color = Color(red = (color.red * (1 - amount)).coerceIn(0f, 1f), green = (color.green * (1 - amount)).coerceIn(0f, 1f), blue = (color.blue * (1 - amount)).coerceIn(0f, 1f), alpha = color.alpha)
