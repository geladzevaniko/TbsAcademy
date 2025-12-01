package com.example.projecttemplate.data.remote.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class ResponseAuthDto (
    val id: Int? = null,
    val token: String? = null,
    val error: String? = null
)

