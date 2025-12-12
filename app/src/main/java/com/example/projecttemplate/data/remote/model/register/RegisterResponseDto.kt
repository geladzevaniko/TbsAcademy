package com.example.projecttemplate.data.remote.model.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponseDto(
    val user: RegisterUserInfoDto? = null,
    val session: RegisterSessionDto? = null
)