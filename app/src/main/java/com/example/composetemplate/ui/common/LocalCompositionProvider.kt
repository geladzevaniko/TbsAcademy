package com.example.composetemplate.ui.common

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.composetemplate.ui.theme.AppColors
import com.example.composetemplate.ui.theme.AppTypography

val LocalSnackbarHostState = staticCompositionLocalOf<SnackbarHostState> {
    error("No SnackbarHostState provided")
}

val LocalCustomColors = staticCompositionLocalOf<AppColors> {
    error("No CustomColors provided")
}

val LocalAppTypography = staticCompositionLocalOf { AppTypography() }
