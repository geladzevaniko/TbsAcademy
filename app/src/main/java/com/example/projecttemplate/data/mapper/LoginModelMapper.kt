package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.dto.auth.AuthDto
import com.example.projecttemplate.domain.model.auth.LoginUser


fun LoginUser.toAuthDto() : AuthDto{
    return AuthDto(
        email = email,
        password = password,
    )
}