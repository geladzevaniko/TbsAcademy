package com.example.projecttemplate.presentation.screen.login

import com.example.projecttemplate.presentation.screen.login.model.LoginModel

sealed class LoginEvent {
    data class Login (val loginUser: LoginModel): LoginEvent()
}