package com.example.projecttemplate.data.mapper.login

import com.example.projecttemplate.data.remote.model.login.LoginSessionDto
import com.example.projecttemplate.domain.model.login.LoginSessionDomain


fun LoginSessionDto.toDomain() = LoginSessionDomain(
    accessToken = accessToken,
    refreshToken = refreshToken,
    tokenType = tokenType,
    expiresIn = expiresIn,
    user = user?.toDomain()
)