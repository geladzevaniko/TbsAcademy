package com.example.projecttemplate.domain.model.register


data class RegisterUser (
    val email: String,
    val password: String,
    val userName: String,
    val repeatPassword: String,
)