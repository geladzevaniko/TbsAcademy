package com.example.composetemplate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.example.composetemplate.ui.common.LocalAppTypography
import com.example.composetemplate.ui.common.LocalCustomColors
import com.example.composetemplate.ui.common.LocalSnackbarHostState

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkCustomColors else LightCustomColors
    val snackbarHostState = remember { SnackbarHostState() }

    CompositionLocalProvider(
        LocalAppTypography provides AppTypography(),
        LocalCustomColors provides colors,
        LocalSnackbarHostState provides snackbarHostState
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