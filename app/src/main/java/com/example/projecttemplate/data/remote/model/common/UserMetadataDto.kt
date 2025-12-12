package com.example.projecttemplate.data.remote.model.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserMetadataDto (
    @SerialName("full_name")
    val userName: String?
)