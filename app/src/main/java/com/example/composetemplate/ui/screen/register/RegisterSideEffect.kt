package com.example.composetemplate.ui.screen.register

sealed interface RegisterSideEffect {
    data class ShowSnackBar(val message: String) : RegisterSideEffect
}