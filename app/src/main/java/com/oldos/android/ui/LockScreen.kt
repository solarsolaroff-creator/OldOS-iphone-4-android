package com.oldos.android.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.roundToInt
import com.oldos.android.R

@Composable
fun LockScreen(onUnlock: () -> Unit) {
    var now by remember { mutableStateOf(Date()) }
    LaunchedEffect(Unit) { while (true) { now = Date(); delay(1000) } }
    val timeFmt = remember { SimpleDateFormat("h:mm", Locale.US) }
    val dayFmt = remember { SimpleDateFormat("EEEE, MMMM d", Locale.US) }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.wallpaper_stars),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // subtle bottom darkening
        Box(Modifier.fillMaxWidth().fillMaxHeight(0.35f).align(Alignment.BottomCenter)
            .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xCC181818)))))

        Column(Modifier.fillMaxSize()) {
            StatusBar(locked = true)
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(128.dp)
                    .background(Color(0xA6000000))
                    .drawBehind {
                        drawRect(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.18f), Color.White.copy(alpha = 0.04f))), size = size.copy(height = size.height * 0.5f))
                        drawLine(Color.Black, Offset(0f, 0f), Offset(size.width, 0f), 2f)
                        drawLine(Color.Black, Offset(0f, size.height), Offset(size.width, size.height), 2f)
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        timeFmt.format(now),
                        fontSize = 72.sp,
                        fontWeight = FontWeight.Light,
                        color = Color.White,
                        style = TextStyle(shadow = Shadow(Color.Black.copy(alpha = 0.5f), Offset(0f, 2f), 2f))
                    )
                    Text(
                        dayFmt.format(now),
                        fontSize = 18.sp,
                        color = Color.White,
                        style = TextStyle(shadow = Shadow(Color.Black.copy(alpha = 0.5f), Offset(0f, 1f), 1f))
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Footer
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(118.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0x99403F3F), Color(0xB31A1919), Color(0xE0101010))
                        )
                    )
                    .drawBehind {
                        drawLine(Color.White.copy(alpha = 0.25f), Offset(0f, 1f), Offset(size.width, 1f), 1f)
                        drawLine(Color.Black, Offset(0f, 0f), Offset(size.width, 0f), 2f)
                    },
                contentAlignment = Alignment.Center
            ) {
                SlideToUnlock(onUnlock = onUnlock)
            }
        }
    }
}

@Composable
private fun SlideToUnlock(onUnlock: () -> Unit) {
    val trackHeight = 54.dp
    val thumbWidth = 76.dp
    val horizontalPadding = 24.dp
    var offsetX by remember { mutableFloatStateOf(0f) }
    var maxDrag by remember { mutableFloatStateOf(1f) }

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth().padding(horizontal = horizontalPadding)
    ) {
        val maxWidthPx = with(LocalDensity.current) { (maxWidth - thumbWidth - 8.dp).toPx() }
        LaunchedEffect(maxWidthPx) { maxDrag = maxWidthPx }

        // Track
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(trackHeight)
                .clip(RoundedCornerShape(12.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF060606), Color(0xFF1A1A1A), Color(0xFF2A2A2A))))
                .drawBehind {
                    drawRoundRect(Color(0xFF7A7A7A), style = androidx.compose.ui.graphics.drawscope.Stroke(1f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(24f, 24f))
                },
            contentAlignment = Alignment.CenterStart
        ) {
            // Shimmer text
            val infinite = rememberInfiniteTransition(label = "shimmer")
            val shimmer by infinite.animateFloat(0f, 1f, infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Restart), label = "s")
            val alpha = (1f - (offsetX / maxDrag)).coerceIn(0f, 1f)
            Text(
                "slide to unlock",
                modifier = Modifier.fillMaxWidth().padding(start = thumbWidth + 8.dp, end = 12.dp),
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                fontWeight = FontWeight.Normal,
                color = Color.White.copy(alpha = 0.35f + 0.45f * ((shimmer - 0.5f) * 2f).let { kotlin.math.abs(it) } * alpha),
                style = TextStyle(shadow = Shadow(Color.Black, Offset(0f, -1f), 1f))
            )

            // Thumb
            Box(
                modifier = Modifier
                    .padding(3.dp)
                    .offset { IntOffset(offsetX.roundToInt(), 0) }
                    .width(thumbWidth)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Brush.verticalGradient(listOf(Color(0xFFE6E6E6), Color(0xFFB0B0B0))))
                    .drawBehind {
                        drawRect(Brush.verticalGradient(listOf(Color(0xFFF5F5F5), Color(0xFFDCDCDC))), size = size.copy(height = size.height / 2))
                    }
                    .draggable(
                        orientation = Orientation.Horizontal,
                        state = rememberDraggableState { delta ->
                            offsetX = (offsetX + delta).coerceIn(0f, maxDrag)
                        },
                        onDragStopped = {
                            if (offsetX > maxDrag * 0.82f) {
                                offsetX = maxDrag
                                onUnlock()
                            } else {
                                animate( offsetX, 0f) { value, _ -> offsetX = value }
                            }
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("❯", fontSize = 34.sp, color = Color(0xFF8A8A8A), fontWeight = FontWeight.Bold)
            }
        }
    }
}
