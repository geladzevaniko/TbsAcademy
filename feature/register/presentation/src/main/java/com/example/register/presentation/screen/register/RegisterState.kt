package com.example.register.presentation.screen.register

import com.example.register.presentation.screen.model.UiFieldModel

data class RegisterState (
    val isLoading: Boolean = false,
    val error: String? = null,
    val fieldGroup: List<List<UiFieldModel>> = emptyList(),
    val fieldValues: Map<Int, String> = emptyMap(),
)