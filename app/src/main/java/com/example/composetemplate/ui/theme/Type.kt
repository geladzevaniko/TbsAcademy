package com.example.composetemplate.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.composetemplate.R


val SnpProDisplay = FontFamily(
    Font(R.font.sfp_pro_display_medium, FontWeight.Medium),
    Font(R.font.sfp_pro_display_bold, FontWeight.Bold),
    Font(R.font.sfp_pro_display_regular, FontWeight.Normal),
)

data class AppTypography(
    val bodyLarge: TextStyle = TextStyle(
        fontFamily = SnpProDisplay,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    val titleLarge: TextStyle = TextStyle(
        fontFamily = SnpProDisplay,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    val labelMedium: TextStyle = TextStyle(
        fontFamily = SnpProDisplay,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),
    val labelNormal: TextStyle = TextStyle(
        fontFamily = SnpProDisplay,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.5.sp
    ),
    val labelSmall: TextStyle = TextStyle(
        fontFamily = SnpProDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.5.sp
    )
)

