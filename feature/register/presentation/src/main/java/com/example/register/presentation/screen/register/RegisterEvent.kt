package com.example.register.presentation.screen.register

sealed class RegisterEvent {
    data class OnFieldChange(val id: Int, val value: String) : RegisterEvent()
    object OnRegisterClick : RegisterEvent()
}