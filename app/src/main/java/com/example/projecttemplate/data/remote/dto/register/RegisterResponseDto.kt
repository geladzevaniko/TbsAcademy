package com.example.projecttemplate.data.remote.dto.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponseDto (
    val accessToken : String
)