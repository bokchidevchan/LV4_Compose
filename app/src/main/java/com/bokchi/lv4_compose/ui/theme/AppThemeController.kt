package com.bokchi.lv4_compose.ui.theme

import androidx.compose.runtime.compositionLocalOf

interface AppThemeController {
    val isDarkMode: Boolean
    fun setDarkMode(dark: Boolean)
    fun toggle()
}

val LocalAppThemeController = compositionLocalOf<AppThemeController> {
    error("AppThemeController not provided")
}

