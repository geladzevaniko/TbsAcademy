package com.example.composetemplate.data.remote.dto.order

import kotlinx.serialization.Serializable

@Serializable
data class StatusUpdateDto(
    val status: String
)
