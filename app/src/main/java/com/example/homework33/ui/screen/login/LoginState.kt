package com.example.homework33.ui.screen.login

data class LoginState(
    val email: String = "",
    val password: String = "",
    val loader: Boolean = false,
    val error: String? = "",
)
