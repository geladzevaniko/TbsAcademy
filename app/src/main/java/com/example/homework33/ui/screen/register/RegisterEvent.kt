package com.example.homework33.ui.screen.register

sealed class RegisterEvent {
    data class OnEmailChanged(val email: String) : RegisterEvent()
    data class OnPasswordChanged(val password: String) : RegisterEvent()
}