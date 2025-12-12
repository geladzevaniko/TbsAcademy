package com.example.projecttemplate.data.remote.model.register

import com.example.projecttemplate.data.remote.model.common.UserMetadataDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterUserInfoDto(
    val id: String?,
    val email: String?,
    @SerialName("created_at")
    val createdAt: String?,
    @SerialName("user_metadata")
    val userMetadata: UserMetadataDto? = null
)