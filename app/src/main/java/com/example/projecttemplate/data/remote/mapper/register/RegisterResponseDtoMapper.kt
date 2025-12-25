package com.example.projecttemplate.data.remote.mapper.register

import com.example.projecttemplate.data.remote.dto.register.RegisterResponseDto
import com.example.projecttemplate.domain.model.register.RegisterResponse


fun RegisterResponseDto.toDomain() = RegisterResponse(
    accessToken = accessToken
)