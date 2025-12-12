package com.example.projecttemplate.data.mapper.login

import com.example.projecttemplate.data.remote.model.login.LoginUserInfoDto
import com.example.projecttemplate.domain.model.login.LoginUserDomain


fun LoginUserInfoDto.toDomain() = LoginUserDomain(
    id = id ?: "",
    email = email,
    fullName = userMetadata?.userName,
    createdAt = createdAt
)