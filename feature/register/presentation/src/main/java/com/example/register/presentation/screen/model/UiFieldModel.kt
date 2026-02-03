package com.example.register.presentation.screen.model

data class UiFieldModel(
    val fieldId: Int,
    val hint: String,
    val text: String? = null,
    val fieldType: String,
    val keyboard: String? = null,
    val required: Boolean = false,
    val isActive: Boolean = true,
    val icon: String? = null
)