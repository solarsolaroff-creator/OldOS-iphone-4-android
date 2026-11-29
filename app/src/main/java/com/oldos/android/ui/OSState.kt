package com.oldos.android.ui

import androidx.compose.runtime.*

enum class Screen { LOCK, HOME, APP }

class OSState {
    var screen by mutableStateOf(Screen.LOCK)
    var currentApp: String? by mutableStateOf(null)
    var selectedPage by mutableIntStateOf(0)

    fun unlock() {
        screen = Screen.HOME
        currentApp = null
    }

    fun openApp(id: String) {
        currentApp = id
        screen = Screen.APP
    }

    fun goHome() {
        screen = Screen.HOME
        currentApp = null
    }

    fun lock() {
        screen = Screen.LOCK
        currentApp = null
    }
}

@Composable
fun rememberOSState(): OSState = remember { OSState() }
