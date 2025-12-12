package com.example.projecttemplate.data.mapper.register

import com.example.projecttemplate.data.remote.model.register.RegisterUserInfoDto
import com.example.projecttemplate.domain.model.register.UserDomain


fun RegisterUserInfoDto.toDomain() = UserDomain(
    id = id ?: "",
    email = email,
    fullName = userMetadata?.userName,
    createdAt = createdAt
)