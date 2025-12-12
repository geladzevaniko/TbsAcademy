package com.example.projecttemplate.data.remote.model.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginDto (
    val email: String,
    val password: String,
)