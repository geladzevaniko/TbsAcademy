package com.example.projecttemplate.presentation.screen.login

import android.provider.ContactsContract

sealed class LoginEvent {
    data class Login(val email: String, val password: String, val rememberME: Boolean): LoginEvent()
}