package com.example.projecttemplate.presentation.screen.login


sealed class LoginEvent {
    data class Login(val email: String, val password: String, val rememberME: Boolean): LoginEvent()
}