package com.example.projecttemplate.data.remote.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class ResponseAuthDto (
    val id: Int? = null,
    val token: String? = null,
    val error: String? = null
)

