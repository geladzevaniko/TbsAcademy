package com.example.projecttemplate.data.remote.model.register

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserInfoDto(
    val id: String?,
    val email: String?,
    @SerialName("created_at")
    val createdAt: String?
)