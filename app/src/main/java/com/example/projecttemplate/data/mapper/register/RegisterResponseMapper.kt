package com.example.projecttemplate.data.mapper.register

import com.example.projecttemplate.data.remote.model.register.RegisterResponseDto
import com.example.projecttemplate.domain.model.register.RegisterResponseDomain

fun RegisterResponseDto.toDomain() = RegisterResponseDomain(
    user = user?.toDomain(),
    session = session?.toDomain()
)