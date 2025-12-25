package com.example.projecttemplate.presentation.screen.login

import android.util.JsonToken


data class LoginState (
    val loader: Boolean = false,
    val error: String? = null,
    val token: String? = null
)