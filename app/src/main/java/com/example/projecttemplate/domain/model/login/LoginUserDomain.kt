package com.example.projecttemplate.domain.model.login

data class LoginUserDomain (
    val id: String,
    val email: String?,
    val fullName: String?,
    val createdAt: String?
)