package com.example.homework33.ui.screen.login

sealed interface LoginSideEffect {
    data object NavigationToHome : LoginSideEffect
}