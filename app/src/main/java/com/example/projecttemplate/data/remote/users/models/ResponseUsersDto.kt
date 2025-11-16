package com.example.projecttemplate.data.remote.users.models

import kotlinx.serialization.Serializable

@Serializable
data class ResponseUsersDto(
    val data: List<UsersDto>
)