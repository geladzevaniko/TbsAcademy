package com.example.composetemplate.ui.theme


import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppColors(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,

    val white: Color,
    val gray: Color,
)

val LightCustomColors = AppColors(
    primary = Color(0xFFFFFFFF),
    onPrimary = Color(0xFF000000),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF464545),
    surface = Color(0xFFD0CCCC),
    onSurface = Color(0xFF1C1C1C),

    white = Color(0xFFFFFFFF),
    gray = Color(0xFFB9B8B8),
)

val DarkCustomColors = AppColors(
    primary = Color(0xFF3DD598),
    onPrimary = Color(0xFFFFFFFF),
    background = Color(0xFF22343C),
    onBackground = Color(0xFFEAEAEA),
    surface = Color(0xFF30444E),
    onSurface = Color(0XFF96A7AF),

    white = Color(0xFFFFFFFF),
    gray = Color(0xFFB9B8B8),
)

val LocalCustomColors = staticCompositionLocalOf<AppColors> {
    error("No CustomColors provided")
}