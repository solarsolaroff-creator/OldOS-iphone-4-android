package com.oldos.android.ui

import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(os: OSState) {
    val layout = remember { HomeLayoutState() }
    val pagerState = rememberPagerState(pageCount = { layout.pages.size })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0B2B4A), Color(0xFF174A7A), Color(0xFF2A6A9E), Color(0xFF0A1E33))
                )
            )
    ) {
        Column(Modifier.fillMaxSize()) {
            StatusBar(locked = false)
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) { page ->
                val apps = layout.pages[page]
                Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 14.dp)) {
                    val rows = apps.chunked(4)
                    rows.forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            row.forEach { id ->
                                IconCell(AppRegistry.get(id), onClick = { os.openApp(id) })
                            }
                            repeat(4 - row.size) { Spacer(Modifier.width(74.dp)) }
                        }
                        Spacer(Modifier.height(18.dp))
                    }
                }
            }

            // Page dots
            Row(Modifier.fillMaxWidth().padding(bottom = 4.dp), horizontalArrangement = Arrangement.Center) {
                repeat(layout.pages.size) { i ->
                    Box(
                        Modifier.size(7.dp).clip(CircleShape)
                            .background(if (pagerState.currentPage == i) Color.White else Color.White.copy(alpha = 0.35f))
                    )
                    if (i < layout.pages.size - 1) Spacer(Modifier.width(7.dp))
                }
            }

            Dock(apps = layout.dock.map { AppRegistry.get(it) }, onOpen = { os.openApp(it) })
            HomeBar(onClick = { os.goHome() })
        }
    }
}

@Composable
fun IconCell(app: AppDef, onClick: () -> Unit, inDock: Boolean = false) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(74.dp).clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .shadow(6.dp, RoundedCornerShape(14.dp), clip = false)
                .clip(RoundedCornerShape(14.dp))
                .background(Brush.verticalGradient(listOf(app.color, darken(app.color, 0.25f))))
                .drawBehind {
                    // gloss
                    drawRect(
                        Brush.verticalGradient(
                            listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.08f), Color.Transparent),
                            startY = 0f, endY = size.height * 0.55f
                        )
                    )
                    // top shine line
                    drawLine(Color.White.copy(alpha = 0.35f), Offset(4f, 1f), Offset(size.width - 4f, 1f), 1.5f)
                },
            contentAlignment = Alignment.Center
        ) {
            val darkText = app.color == Color(0xFFF7F7F7) || app.color == Color(0xFFF7E06B) || app.color == Color(0xFFECE6D8) || app.color == Color(0xFFE8D9A8) || app.color == Color(0xFFFFD54A)
            Text(
                text = app.iconText,
                fontSize = if (app.iconText.length <= 2) 20.sp else 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (darkText) Color(0xFF333333) else Color.White,
                textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = app.label,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            style = TextStyle(shadow = Shadow(Color.Black.copy(alpha = 0.9f), Offset(0f, 2f), 2f))
        )
    }
}

@Composable
private fun Dock(apps: List<AppDef>, onOpen: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
    ) {
        // Dock shelf
        Box(
            Modifier
                .fillMaxWidth()
                .height(96.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0x66FFFFFF), Color(0x22FFFFFF), Color(0x44B0C4D8))
                    )
                )
                .drawBehind {
                    drawLine(Color.White.copy(alpha = 0.7f), Offset(0f, 0f), Offset(size.width, 0f), 2f)
                    drawLine(Color.White.copy(alpha = 0.25f), Offset(0f, 2f), Offset(size.width, 2f), 1f)
                }
        )
        Row(
            modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter).padding(top = 4.dp, start = 14.dp, end = 14.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            apps.forEach { app -> IconCell(app, onClick = { onOpen(app.id) }, inDock = true) }
        }
    }
}

private fun darken(color: Color, amount: Float): Color {
    return Color(
        red = (color.red * (1 - amount)).coerceIn(0f, 1f),
        green = (color.green * (1 - amount)).coerceIn(0f, 1f),
        blue = (color.blue * (1 - amount)).coerceIn(0f, 1f),
        alpha = color.alpha
    )
}
