package com.example.projecttemplate.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FieldItems(
    @SerialName("field_id") val fieldId: Int,
    @SerialName("hint") val hint: String,
    @SerialName("field_type") val fieldType: String,
    @SerialName("keyboard") val keyboard: String? = null,
    @SerialName("required") val required: Boolean = false,
    @SerialName("is_active") val isActive: Boolean = true,
    @SerialName("icon") val icon: String? = null
)