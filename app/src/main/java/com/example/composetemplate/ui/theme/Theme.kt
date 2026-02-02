package com.example.composetemplate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.example.composetemplate.ui.common.LocalSnackbarHostState

@Composable
fun TbcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        darkTheme -> tbcAppDarkColors
        else -> tbcAppLightColors
    }

    val snackbarHostState = remember { SnackbarHostState() }

    CompositionLocalProvider(
        LocalColor provides colorScheme,
        LocalFixedColor provides tbsAppFixedColors,
        LocalTypography provides AppTypography(),
        LocalSnackbarHostState provides snackbarHostState

    ) {
        MaterialTheme(
            typography = Typography(),
            content = content
        )
    }
}