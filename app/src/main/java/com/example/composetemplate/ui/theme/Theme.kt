package com.example.composetemplate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkCustomColors else LightCustomColors

    CompositionLocalProvider(
        LocalAppTypography provides AppTypography(),
                LocalCustomColors provides colors
    ) {
        MaterialTheme(
            content = content
        )
    }
}

object CustomTheme {
    val colors: AppColors
        @Composable
        get() = LocalCustomColors.current

    val typography: AppTypography
        @Composable
        get() = LocalAppTypography.current
}