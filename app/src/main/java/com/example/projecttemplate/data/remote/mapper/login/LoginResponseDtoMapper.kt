package com.example.projecttemplate.data.remote.mapper.login

import com.example.projecttemplate.data.remote.dto.login.LoginResponseDto
import com.example.projecttemplate.domain.model.login.LoginResponse


fun LoginResponseDto.toDomain() = LoginResponse(
    token = token,
    name = name,
    id = id
)