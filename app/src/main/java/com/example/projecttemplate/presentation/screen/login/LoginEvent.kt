package com.example.projecttemplate.presentation.screen.login

import com.example.projecttemplate.domain.model.auth.LoginUser


sealed class LoginEvent {
    data class Login(val loginModel: LoginUser): LoginEvent()
}