package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.local.entity.UsersEntity
import com.example.projecttemplate.data.remote.model.UsersDto


fun UsersDto.toEntity() = UsersEntity(
    id = id,
    fullName = fullName,
    email = email,
    activationStatus = activationStatus,
    lastActiveDescription = lastActiveDescription,
    lastActiveEpoch = lastActiveEpoch,
    profileImageUrl = profileImageUrl
)