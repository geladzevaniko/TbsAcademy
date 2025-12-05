package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.model.UsersDto
import com.example.projecttemplate.domain.model.GetUsers


fun UsersDto.toDomain(): GetUsers{
    return GetUsers(
        id = id,
        fullName = fullName,
        email = email,
        activationStatus = activationStatus,
        lastActiveEpoch = lastActiveEpoch,
        lastActiveDescription = lastActiveDescription,
        profileImageUrl = profileImageUrl
    )
}

fun List<UsersDto>.toDomain() = this.map { it.toDomain() }
