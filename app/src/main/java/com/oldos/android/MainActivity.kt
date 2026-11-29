package com.oldos.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import com.oldos.android.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OldOSApp() }
    }
}

@Composable
fun OldOSApp() {
    val os = rememberOSState()
    var appVisible by remember { mutableStateOf(false) }

    LaunchedEffect(os.screen) {
        appVisible = os.screen == Screen.APP
    }

    BackHandler(enabled = os.screen != Screen.LOCK) {
        when (os.screen) {
            Screen.APP -> os.goHome()
            Screen.HOME -> os.lock()
            Screen.MULTITASKING -> os.toggleMultitasking()
            Screen.LOCK -> {}
        }
    }

    val appScale by animateFloatAsState(
        targetValue = if (appVisible) 1f else 0.85f,
        animationSpec = tween(260),
        label = "appScale"
    )
    val appAlpha by animateFloatAsState(
        targetValue = if (appVisible) 1f else 0f,
        animationSpec = tween(220),
        label = "appAlpha"
    )

    Box(Modifier.fillMaxSize().background(Color.Black)) {
        when (os.screen) {
            Screen.LOCK -> LockScreen(onUnlock = { os.unlock() })
            Screen.HOME -> HomeScreen(os = os)
            Screen.MULTITASKING -> HomeScreen(os = os)
            Screen.APP -> Box(
                Modifier.graphicsLayer {
                    scaleX = appScale
                    scaleY = appScale
                    alpha = appAlpha
                }
            ) { AppShell(os = os) }
        }
    }
}
