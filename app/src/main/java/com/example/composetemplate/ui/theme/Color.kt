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
    val onSurfaceSecondary: Color,
)

object AppFixedColors {
    val White = Color(0xFFFFFFFF)
    val Transparent = Color(0xFFFFFFFF)
}

val LightCustomColors = AppColors(
    primary = Color(0xFFFFFFFF),
    onPrimary = Color(0xFF000000),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFFA19F9F),
    surface = Color(0xFFE8E4E4),
    onSurface = Color(0xFF1C1C1C),
    onSurfaceSecondary = Color(0xFF424242),
)

val DarkCustomColors = AppColors(
    primary = Color(0xFF3DD598),
    onPrimary = Color(0xFFFFFFFF),
    background = Color(0xFF22343C),
    onBackground = Color(0xFF2A3C44),
    surface = Color(0xFF30444E),
    onSurface = Color(0xFFFFFFFF),
    onSurfaceSecondary = Color(0XFF96A7AF),
)
