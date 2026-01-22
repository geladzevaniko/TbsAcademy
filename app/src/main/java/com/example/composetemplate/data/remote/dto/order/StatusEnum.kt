package com.example.composetemplate.data.remote.dto.order

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class StatusEnum {
    @SerialName("PENDING")
    PENDING,
    @SerialName("DELIVERED")
    DELIVERED,
    @SerialName("CANCELED")
    CANCELED
}