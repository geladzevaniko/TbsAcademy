package com.example.projecttemplate.domain.model.register

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserMetadata (
    @SerialName("full_name")
    val userName: String
)