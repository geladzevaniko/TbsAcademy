package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.models.auth.ResponseAuthDto
import com.example.projecttemplate.domain.model.auth.AuthResponseModel


fun ResponseAuthDto.toDomain() : AuthResponseModel{
    return AuthResponseModel(
        id = id,
        token = token,
        error = error
    )
}