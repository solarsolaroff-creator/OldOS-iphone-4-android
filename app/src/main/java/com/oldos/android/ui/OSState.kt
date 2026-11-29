package com.oldos.android.ui

import androidx.compose.runtime.*

enum class Screen { LOCK, HOME, APP, MULTITASKING }

class OSState {
    var screen by mutableStateOf(Screen.LOCK)
    var currentApp: String? by mutableStateOf(null)
    var selectedPage by mutableIntStateOf(0)
    var openFolder: HomeNode.Folder? by mutableStateOf(null)
    var recentApps = mutableStateListOf<String>()

    fun unlock() { screen = Screen.HOME; currentApp = null }
    fun openApp(id: String) {
        if (id != "HS" && !recentApps.contains(id)) recentApps.add(0, id)
        if (recentApps.size > 8) recentApps.removeAt(recentApps.lastIndex)
        currentApp = id; screen = Screen.APP; openFolder = null
    }
    fun goHome() { screen = Screen.HOME; currentApp = null; openFolder = null }
    fun lock() { screen = Screen.LOCK; currentApp = null; openFolder = null }
    fun toggleMultitasking() { screen = if (screen == Screen.MULTITASKING) Screen.HOME else Screen.MULTITASKING }
}

@Composable
fun rememberOSState(): OSState = remember { OSState() }
