package com.example.projecttemplate.data.mapper.login

import com.example.projecttemplate.data.remote.model.login.LoginResponseDto
import com.example.projecttemplate.domain.model.login.LoginResponseDomain

fun LoginResponseDto.toDomain() = LoginResponseDomain(
    accessToken = accessToken,
    refreshToken = refreshToken,
    expiresIn = expiresIn,
    expiresAt = expiresAt,
    tokenType = tokenType,
    user = user?.toDomain(),
)