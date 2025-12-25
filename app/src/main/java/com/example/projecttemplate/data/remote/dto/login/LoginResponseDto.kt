package com.example.projecttemplate.data.remote.dto.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto (
    val userId : Int,
    val userName : String,
    val accessToken : String
)