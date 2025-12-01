package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.models.users.UsersDto
import com.example.projecttemplate.domain.model.users.GetUsers

fun UsersDto.UsersModelDto.toDomain(): GetUsers {
    return GetUsers(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        avatar = avatar
    )
}