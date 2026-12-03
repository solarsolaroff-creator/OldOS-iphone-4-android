package com.oldos.android.ui

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oldos.android.R

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(os: OSState) {
    val context = LocalContext.current
    val ipaVersion = IpaStore.version.intValue
    val androidVersion = AndroidAppStore.version.intValue
    val importedIpas = remember(ipaVersion) { IpaStore.load(context) }
    val importedAndroid = remember(androidVersion) { AndroidAppStore.load(context) }
    val layout = remember { HomeLayoutState() }
    val ipaNodes = importedIpas.map { HomeNode.App("ipa:${it.path}|${it.name}") }
    val androidNodes = importedAndroid.map { HomeNode.App("andapp:${it.packageName}|${it.name}") }
    val extraNodes = androidNodes + ipaNodes
    val pages = remember(layout, extraNodes.size, ipaVersion, androidVersion) {
        if (extraNodes.isEmpty()) layout.pages else layout.pages + extraNodes.chunked(16)
    }
    val pagerState = rememberPagerState(pageCount = { pages.size })

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.wallpaper_stars),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.fillMaxSize()) {
            StatusBar(locked = false)
            Box(Modifier.weight(1f)) {
                HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                    val nodes = pages[page]
                    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 14.dp)) {
                        nodes.chunked(4).forEach { row ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                row.forEach { node ->
                                    when (node) {
                                        is HomeNode.App -> {
                                            val id = node.id
                                            when {
                                                id.startsWith("ipa:") -> {
                                                    val payload = id.removePrefix("ipa:")
                                                    val name = payload.substringAfter("|", payload.substringAfterLast('/'))
                                                    val path = payload.substringBefore("|")
                                                    IconCell(AppDef(name, color = Color(0xFFB0B0B0), icon = "IPA", darkText = true), onClick = { launchIpa(context, path, name) })
                                                }
                                                id.startsWith("andapp:") -> {
                                                    val payload = id.removePrefix("andapp:")
                                                    val name = payload.substringAfter("|", payload)
                                                    IconCell(AppDef(name, color = Color(0xFF7AC943), icon = "A", darkText = false), onClick = { os.openApp(id) })
                                                }
                                                else -> IconCell(AppRegistry.get(id), onClick = { os.openApp(id) })
                                            }
                                        }
                                        is HomeNode.Folder -> FolderIcon(node, onClick = { os.openFolder = node })
                                    }
                                }
                                repeat(4 - row.size) { Spacer(Modifier.width(74.dp)) }
                            }
                            Spacer(Modifier.height(18.dp))
                        }
                    }
                }

                if (os.openFolder != null) {
                    FolderOverlay(folder = os.openFolder!!, onClose = { os.openFolder = null }, onOpenApp = { os.openApp(it) })
                }
                if (os.screen == Screen.MULTITASKING) {
                    MultitaskingBar(os = os)
                }
            }

            Row(Modifier.fillMaxWidth().padding(bottom = 4.dp), horizontalArrangement = Arrangement.Center) {
                repeat(pages.size) { i ->
                    Box(Modifier.size(7.dp).clip(CircleShape).background(if (pagerState.currentPage == i) Color.White else Color.White.copy(alpha = 0.35f)))
                    if (i < pages.size - 1) Spacer(Modifier.width(7.dp))
                }
            }
            Dock(apps = layout.dock.map { AppRegistry.get(it) }, onOpen = { os.openApp(it) })
            HomeBar(onClick = { if (os.openFolder != null) os.openFolder = null else if (os.screen == Screen.MULTITASKING) os.toggleMultitasking() else os.goHome() }, onLongClick = { os.toggleMultitasking() })
        }
    }
}

@Composable
fun IconCell(app: AppDef, onClick: () -> Unit, inDock: Boolean = false) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(74.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClick() }
    ) {
        if (app.drawable != null) {
            Image(
                painter = painterResource(app.drawable),
                contentDescription = app.label,
                modifier = Modifier.size(60.dp).shadow(6.dp, RoundedCornerShape(14.dp), clip = false).clip(RoundedCornerShape(14.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .shadow(6.dp, RoundedCornerShape(14.dp), clip = false)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.verticalGradient(listOf(app.color, darken(app.color, 0.25f))))
                    .drawBehind {
                        drawRect(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.08f), Color.Transparent), startY = 0f, endY = size.height * 0.55f))
                        drawLine(Color.White.copy(alpha = 0.35f), Offset(4f, 1f), Offset(size.width - 4f, 1f), 1.5f)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(app.icon, fontSize = if (app.icon.length <= 2) 20.sp else 18.sp, fontWeight = FontWeight.Bold, color = if (app.darkText) Color(0xFF333333) else Color.White, textAlign = TextAlign.Center)
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(app.label, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center, style = TextStyle(shadow = Shadow(Color.Black.copy(alpha = 0.9f), Offset(0f, 2f), 2f)))
    }
}

@Composable
private fun FolderIcon(folder: HomeNode.Folder, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(74.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClick() }) {
        Box(
            Modifier.size(60.dp).shadow(6.dp, RoundedCornerShape(14.dp), clip = false).clip(RoundedCornerShape(14.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF7E8FA3), Color(0xFF556577))))
                .padding(5.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                folder.apps.take(9).chunked(3).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        row.forEach { id ->
                            val a = AppRegistry.get(id)
                            Box(Modifier.size(14.dp).clip(RoundedCornerShape(3.dp)).background(a.color))
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(folder.name, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis, style = TextStyle(shadow = Shadow(Color.Black.copy(alpha = 0.9f), Offset(0f, 2f), 2f)))
    }
}

@Composable
private fun FolderOverlay(folder: HomeNode.Folder, onClose: () -> Unit, onOpenApp: (String) -> Unit) {
    Box(Modifier.fillMaxSize().background(Color(0x99000000)).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClose() }, contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier.padding(top = 70.dp, start = 18.dp, end = 18.dp).clip(RoundedCornerShape(18.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFFE9EDF2), Color(0xFFB8C3CF))))
                .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) {}
                .padding(16.dp)
        ) {
            Text(folder.name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4A5968), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            folder.apps.chunked(4).forEach { row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    row.forEach { id -> IconCell(AppRegistry.get(id), onClick = { onOpenApp(id) }) }
                    repeat(4 - row.size) { Spacer(Modifier.width(74.dp)) }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun Dock(apps: List<AppDef>, onOpen: (String) -> Unit) {
    Box(Modifier.fillMaxWidth().height(104.dp)) {
        Box(
            Modifier.fillMaxWidth().height(96.dp).align(Alignment.BottomCenter)
                .background(Brush.verticalGradient(listOf(Color(0x66FFFFFF), Color(0x22FFFFFF), Color(0x44B0C4D8))))
                .drawBehind {
                    drawLine(Color.White.copy(alpha = 0.7f), Offset(0f, 0f), Offset(size.width, 0f), 2f)
                    drawLine(Color.White.copy(alpha = 0.25f), Offset(0f, 2f), Offset(size.width, 2f), 1f)
                }
        )
        Row(Modifier.fillMaxWidth().align(Alignment.TopCenter).padding(top = 4.dp, start = 14.dp, end = 14.dp), horizontalArrangement = Arrangement.SpaceAround) {
            apps.forEach { app -> IconCell(app, onClick = { onOpen(app.id) }, inDock = true) }
        }
    }
}

@Composable
private fun MultitaskingBar(os: OSState) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Column(
            Modifier.fillMaxWidth().height(120.dp)
                .background(Brush.verticalGradient(listOf(Color(0xCC2A2A2A), Color(0xEE111111))))
                .padding(top = 8.dp, start = 12.dp, end = 12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                val apps = if (os.recentApps.isEmpty()) listOf("Settings", "Mail", "Safari", "iPod") else os.recentApps.take(4)
                apps.forEach { id ->
                    val app = AppRegistry.get(id)
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { os.openApp(id) }) {
                        Box(Modifier.size(52.dp).clip(RoundedCornerShape(12.dp)).background(app.color), contentAlignment = Alignment.Center) {
                            Text(app.icon, color = if (app.darkText) Color(0xFF333333) else Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(app.label, color = Color.White, fontSize = 10.sp, maxLines = 1)
                    }
                }
            }
        }
    }
}

private fun launchIpa(context: Context, path: String, name: String) {
    val file = java.io.File(path)
    if (!file.exists()) {
        Toast.makeText(context, "IPA не найден: $name", Toast.LENGTH_SHORT).show()
        return
    }
    val touchhlePkgs = listOf("org.touchhle.android", "com.touchhle.android")
    for (pkg in touchhlePkgs) {
        val launch = context.packageManager.getLaunchIntentForPackage(pkg)
        if (launch != null) {
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            launch.putExtra("app", path)
            launch.putExtra("path", path)
            context.startActivity(launch)
            return
        }
    }
    Toast.makeText(context, "Для запуска IPA нужен touchHLE. Файл: ${file.name}", Toast.LENGTH_LONG).show()
}

private fun darken(color: Color, amount: Float): Color = Color(
    red = (color.red * (1 - amount)).coerceIn(0f, 1f),
    green = (color.green * (1 - amount)).coerceIn(0f, 1f),
    blue = (color.blue * (1 - amount)).coerceIn(0f, 1f),
    alpha = color.alpha
)
