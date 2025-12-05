package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.local.entity.UsersEntity
import com.example.projecttemplate.domain.model.GetUsers

fun UsersEntity.toDomain() = GetUsers(
    id = id,
    fullName = fullName,
    email = email,
    activationStatus = activationStatus,
    lastActiveDescription = lastActiveDescription,
    lastActiveEpoch = lastActiveEpoch,
    profileImageUrl = profileImageUrl
)