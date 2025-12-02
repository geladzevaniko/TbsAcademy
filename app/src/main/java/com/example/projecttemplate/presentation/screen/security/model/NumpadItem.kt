package com.example.projecttemplate.presentation.screen.security.model

data class NumpadItem (
    val id: Int,
    val text: String? = null,
    val icon: Int? = null,
    val type: NumpadType = NumpadType.BUTTON,
    val usage: ButtonUsage = ButtonUsage.DIGIT
)