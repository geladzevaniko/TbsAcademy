package com.example.projecttemplate.data.remote.model.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto(
    val email: String,
    val password: String,
)