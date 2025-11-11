package com.example.projecttemplate.models

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse (
    val id: Int? = null,
    val token: String? = null,
    val error: String? = null
)

