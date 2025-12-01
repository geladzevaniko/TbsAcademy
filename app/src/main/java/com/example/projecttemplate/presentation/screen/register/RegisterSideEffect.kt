package com.example.projecttemplate.presentation.screen.register

import androidx.annotation.StringRes
import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface RegisterSideEffect : BaseSideEffect {
    data object NavigateToLogin: RegisterSideEffect
    data class ShowError(val errorMessage: String): RegisterSideEffect
    data class ShowErrorMessage(@StringRes val messageRes: Int): RegisterSideEffect
}