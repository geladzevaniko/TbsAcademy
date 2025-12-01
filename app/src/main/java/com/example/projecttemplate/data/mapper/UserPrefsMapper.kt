package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.domain.model.local_user.LocalUser


fun UsersPrefs.toDomain() : LocalUser{
    return LocalUser(
        firstName = firstName,
        lastName = lastName,
        email = email
    )
}