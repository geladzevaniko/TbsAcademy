package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.presentation.util.GenericString

data class RegisterState (
    val loader: Boolean = false,
    val errorEvent: GenericString? = null,
)