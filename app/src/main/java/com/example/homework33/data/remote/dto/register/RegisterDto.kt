package com.example.homework33.data.remote.dto.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto (
    val email: String,
    val password: String,
)