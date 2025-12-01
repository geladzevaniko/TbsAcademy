package com.example.projecttemplate.domain.model.auth

data class AuthResponseModel(
    val id: Int? = null,
    val token: String? = null,
    val error: String? = null
)