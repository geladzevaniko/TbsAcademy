package com.example.composetemplate.ui.screen

import com.example.composetemplate.ui.screen.model.UiFieldModel

data class RegisterState (
    val isLoading: Boolean = false,
    val error: String? = null,
    val fieldGroup: List<List<UiFieldModel>> = emptyList(),
    val fieldValues: Map<Int, String> = emptyMap(),
)