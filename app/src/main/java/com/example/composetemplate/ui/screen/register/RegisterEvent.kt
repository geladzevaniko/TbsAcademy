package com.example.composetemplate.ui.screen.register

sealed class RegisterEvent {
    data class OnFieldChange(val id: Int, val value: String) : RegisterEvent()
    object OnRegisterClick : RegisterEvent()
}