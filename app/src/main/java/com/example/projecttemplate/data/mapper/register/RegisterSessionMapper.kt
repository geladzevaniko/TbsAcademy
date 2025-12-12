package com.example.projecttemplate.data.mapper.register

import com.example.projecttemplate.data.remote.model.register.RegisterSessionDto
import com.example.projecttemplate.domain.model.register.RegisterSessionDomain


fun RegisterSessionDto.toDomain() = RegisterSessionDomain(
    accessToken = accessToken,
    refreshToken = refreshToken,
    tokenType = tokenType,
    expiresIn = expiresIn,
    user = user?.toDomain()
)