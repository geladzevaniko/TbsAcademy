package com.example.composetemplate.domain.model


data class FieldModel(
    val fieldId: Int,
    val hint: String,
    val text: String? = null,
    val fieldType: String,
    val keyboard: String? = null,
    val required: Boolean = false,
    val isActive: Boolean = true,
    val icon: String? = null
)