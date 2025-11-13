package com.example.projecttemplate.data.remote.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class AuthDto(
    val email: String,
    val password: String,
)