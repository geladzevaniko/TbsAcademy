package com.example.projecttemplate.presentation.screen.register

sealed class RegisterEvent {
    data class Register(val email: String, val password: String): RegisterEvent()
}