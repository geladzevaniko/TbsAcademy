package com.example.homework33.ui.screen.register

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val loader: Boolean = false,
    val error: String? = null
)
