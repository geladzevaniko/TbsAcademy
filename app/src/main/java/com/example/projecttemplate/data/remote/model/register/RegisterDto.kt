package com.example.projecttemplate.data.remote.model.register

import com.example.projecttemplate.data.remote.model.common.UserMetadataDto
import kotlinx.serialization.Serializable

@Serializable
data class RegisterDto(
    val email: String,
    val password: String,
    val data: UserMetadataDto? = null
)