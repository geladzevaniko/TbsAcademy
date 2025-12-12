package com.example.projecttemplate.data.remote.model.login

import com.example.projecttemplate.data.remote.model.common.UserMetadataDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginUserInfoDto (
    val id: String?,
    val email: String?,
    @SerialName("created_at")
    val createdAt: String?,
    @SerialName("user_metadata")
    val userMetadata: UserMetadataDto? = null
)