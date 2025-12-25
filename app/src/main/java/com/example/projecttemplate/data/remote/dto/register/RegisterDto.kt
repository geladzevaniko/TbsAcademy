package com.example.projecttemplate.data.remote.dto.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto (
    val email : String,
    val password : String,
    val userName : String,
    val phoneNumber : String,
    val oneTimePassword : String,
    val department : String,
)