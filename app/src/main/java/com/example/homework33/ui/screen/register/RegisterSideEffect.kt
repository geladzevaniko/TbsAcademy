package com.example.homework33.ui.screen.register

sealed interface RegisterSideEffect {
    data object NavigationToLogin : RegisterSideEffect
}