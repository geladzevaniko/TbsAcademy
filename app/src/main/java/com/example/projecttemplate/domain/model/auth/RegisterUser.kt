package com.example.projecttemplate.domain.model.auth


data class RegisterUser(
    val email: String,
    val password: String,
    val repeatPassword : String
)