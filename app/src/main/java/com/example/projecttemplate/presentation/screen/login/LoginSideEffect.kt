package com.example.projecttemplate.presentation.screen.login


sealed interface LoginSideEffect {
    data object NavigateToHome: LoginSideEffect
    data class ShowError(val errorMessage: String): LoginSideEffect
}