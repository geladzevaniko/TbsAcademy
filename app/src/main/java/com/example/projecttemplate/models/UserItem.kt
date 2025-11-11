package com.example.projecttemplate.models

import kotlinx.serialization.Serializable

@Serializable
data class UserItem(
    val email: String,
    val password: String,
)