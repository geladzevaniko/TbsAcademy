package com.example.projecttemplate.domain.model.register

data class RegisterUser (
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
