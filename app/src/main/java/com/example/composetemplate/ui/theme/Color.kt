package com.example.composetemplate.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalColor = compositionLocalOf { TbsColors() }
val LocalFixedColor = compositionLocalOf { TbsFixedColors() }

val TbcAppColor: TbsColors
    @Composable
    @ReadOnlyComposable
    get() = LocalColor.current

val TbcAppFixedColor: TbsFixedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalFixedColor.current

data class TbsColors(
    val primary: Color = Color.Unspecified,
    val onPrimary: Color = Color.Unspecified,
    val background: Color = Color.Unspecified,
    val onBackground: Color = Color.Unspecified,
    val onBackgroundSecondary: Color = Color.Unspecified,
    val surface: Color = Color.Unspecified,
    val onSurface: Color = Color.Unspecified,
)

data class TbsFixedColors(
    val black: Color = Color.Unspecified,
    val white: Color = Color.Unspecified,
    val transparent: Color = Color.Unspecified,
    val lightGray: Color = Color.Unspecified,
    val blue: Color = Color.Unspecified,
)

internal val tbcAppLightColors = TbsColors(
    primary = Color(0xFF0064D2),
    onPrimary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF101010),
    onBackgroundSecondary = Color(0xFF7A7A7A),
    surface = Color(0xFFF5F5F5),
    onSurface = Color(0xFF9F9D9D),
)

internal val tbcAppDarkColors = TbsColors(
    primary = Color(0xFF5A9BFF),
    onPrimary = Color(0xFF000000),
    background = Color(0xFF2C2E36),
    onBackground = Color(0xFFFFFFFF),
    onBackgroundSecondary = Color(0xFF4B4B4B),
    surface = Color(0xFFF5F5F5),
    onSurface = Color(0xFFECE9E9),
)

internal val tbsAppFixedColors = TbsFixedColors(
    black = Color(0xFF000000),
    white = Color(0xFFFFFFFF),
    transparent = Color(0x00FFFFFF),
    lightGray = Color(0xFFF3F1F1),
    blue = Color(0xFF0a4bff),
)
