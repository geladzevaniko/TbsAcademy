package com.example.composetemplate.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class FieldDto(
    @SerialName("field_id")
    val fieldId: Int,
    val hint: String,
    val text: String? = null,
    @SerialName("field_type")
    val fieldType: String,
    @SerialName("keyboard")
    val keyboard: String? = null,
    val required: Boolean = false,
    @SerialName("is_active")
    val isActive: Boolean = true,
    val icon: String? = null
)