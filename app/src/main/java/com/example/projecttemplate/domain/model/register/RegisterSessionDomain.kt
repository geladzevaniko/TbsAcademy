package com.example.projecttemplate.domain.model.register

data class RegisterSessionDomain(
    val accessToken: String?,
    val refreshToken: String?,
    val tokenType: String?,
    val expiresIn: Int?,
    val user: UserDomain?
)