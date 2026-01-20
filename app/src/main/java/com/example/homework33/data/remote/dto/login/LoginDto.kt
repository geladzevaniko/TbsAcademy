package com.example.homework33.data.remote.dto.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginDto (
    val email: String,
    val password: String,
)