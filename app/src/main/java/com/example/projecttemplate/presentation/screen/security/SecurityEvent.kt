package com.example.projecttemplate.presentation.screen.security

sealed class SecurityEvent{
    data class GetPassCode(val passCodeNum : String) : SecurityEvent()
    data object RemoveLastDigit : SecurityEvent()
}