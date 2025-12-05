package com.example.projecttemplate.presentation.screen.mapper

import com.example.projecttemplate.domain.model.GetUsers
import com.example.projecttemplate.presentation.screen.UsersModel

fun GetUsers.toPresentation() : UsersModel{
    return UsersModel(
        id = id,
        fullName = fullName,
        email = email,
        activationStatus = activationStatus,
        lastActiveDescription = lastActiveDescription,
        lastActiveEpoch = lastActiveEpoch,
        profileImageUrl = profileImageUrl
    )
}

fun List<GetUsers>.toPresentation() = this.map { it.toPresentation() }
