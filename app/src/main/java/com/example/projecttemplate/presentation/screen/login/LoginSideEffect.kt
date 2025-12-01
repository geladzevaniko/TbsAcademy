package com.example.projecttemplate.presentation.screen.login

import androidx.annotation.StringRes
import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect
import com.example.projecttemplate.presentation.screen.register.RegisterSideEffect

sealed interface LoginSideEffect : BaseSideEffect {
    data object NavigateToHome: LoginSideEffect
    data class ShowError(val errorMessage: String): LoginSideEffect
//    data class ShowErrorMessage(@StringRes val messageRes: Int): LoginSideEffect
}