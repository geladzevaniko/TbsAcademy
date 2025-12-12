package com.example.projecttemplate.data.remote.model.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    val user: LoginUserInfoDto? = null,
    val session: LoginSessionDto? = null
)