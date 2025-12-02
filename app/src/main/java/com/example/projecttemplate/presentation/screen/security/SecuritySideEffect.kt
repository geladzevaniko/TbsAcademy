package com.example.projecttemplate.presentation.screen.security

import androidx.annotation.StringRes

sealed interface SecuritySideEffect {
    data class ShowMessage(@StringRes val showMessage: Int) : SecuritySideEffect
}