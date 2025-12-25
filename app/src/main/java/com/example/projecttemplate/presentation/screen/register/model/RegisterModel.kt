package com.example.projecttemplate.presentation.screen.register.model

data class RegisterModel (
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val department: String,
    val password : String,
    val oneTimePassword : String,
    val confirmPassword : String,
    val privacyPolicy : Boolean
)

