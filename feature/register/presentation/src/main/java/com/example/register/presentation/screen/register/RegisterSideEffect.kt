package com.example.register.presentation.screen.register

sealed interface RegisterSideEffect {
    data class ShowSnackBar(val message: String) : RegisterSideEffect
}