package com.example.projecttemplate.data.remote.model.login

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    @SerialName("access_token")
    val accessToken: String?,
    @SerialName("refresh_token")
    val refreshToken: String?,
    @SerialName("expires_in")
    val expiresIn: Int?,
    @SerialName("expires_at")
    val expiresAt: Long?,
    @SerialName("token_type")
    val tokenType: String?,
    val user: LoginUserInfoDto? = null
)