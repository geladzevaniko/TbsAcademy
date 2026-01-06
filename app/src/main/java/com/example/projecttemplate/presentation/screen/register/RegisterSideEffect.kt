package com.example.projecttemplate.presentation.screen.register

import androidx.annotation.StringRes

sealed interface RegisterSideEffect{
    data object NavigateToLogin: RegisterSideEffect
    data class ShowError(val errorMessage: String): RegisterSideEffect
    data class ShowErrorMessage(@StringRes val messageRes: Int): RegisterSideEffect
}