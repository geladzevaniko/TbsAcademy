package com.example.projecttemplate.domain.model.login


data class LoginResponseDomain(
    val accessToken: String?,
    val refreshToken: String?,
    val expiresIn: Int?,
    val expiresAt: Long?,
    val tokenType: String?,
    val user: LoginUserDomain?,
)