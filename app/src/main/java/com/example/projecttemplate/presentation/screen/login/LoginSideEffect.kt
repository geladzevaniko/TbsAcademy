package com.example.projecttemplate.presentation.screen.login

import androidx.annotation.StringRes

sealed interface LoginSideEffect {
    data object NavigateToHome : LoginSideEffect
    data class ShowErrorMessage(@StringRes val messageRes: Int) : LoginSideEffect
}