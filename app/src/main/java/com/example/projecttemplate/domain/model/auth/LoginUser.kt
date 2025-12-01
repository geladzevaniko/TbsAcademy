package com.example.projecttemplate.domain.model.auth

data class LoginUser(
    val email: String,
    val password: String,
    val rememberMe : Boolean = false
)