package com.example.projecttemplate.domain.model.login


data class LoginResponseDomain(
    val user: LoginUserDomain?,
    val session: LoginSessionDomain?
)