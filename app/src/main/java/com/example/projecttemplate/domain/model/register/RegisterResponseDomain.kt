package com.example.projecttemplate.domain.model.register

data class RegisterResponseDomain(
    val user: UserDomain?,
    val session: RegisterSessionDomain?
)