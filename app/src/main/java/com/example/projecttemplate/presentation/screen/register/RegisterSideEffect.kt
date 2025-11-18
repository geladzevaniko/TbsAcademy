package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface RegisterSideEffect : BaseSideEffect {
    data object NavigateToLogin: RegisterSideEffect
    data class ShowError(val errorMessage: String): RegisterSideEffect
}