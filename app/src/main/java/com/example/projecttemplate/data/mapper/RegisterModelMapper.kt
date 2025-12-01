package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.models.auth.AuthDto
import com.example.projecttemplate.domain.model.auth.RegisterUser

fun RegisterUser.toAuthDto() : AuthDto{
    return AuthDto(
        email = email,
        password = password,
    )
}