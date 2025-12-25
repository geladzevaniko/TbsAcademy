package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.presentation.util.GenericString


sealed interface RegisterSideEffect {
    data object NavigateToLogin : RegisterSideEffect
    data class ShowErrorEvent(val errorEvent: GenericString) : RegisterSideEffect
}