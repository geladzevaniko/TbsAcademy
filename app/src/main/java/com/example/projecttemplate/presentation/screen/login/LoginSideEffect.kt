package com.example.projecttemplate.presentation.screen.login

import com.example.projecttemplate.presentation.util.GenericString

sealed interface LoginSideEffect {
    data class ShowErrorEvent(val errorEvent: GenericString) : LoginSideEffect
    data object NavigateToHome : LoginSideEffect
}