package com.example.projecttemplate.data.remote.dto.login

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto (
    val id : Int,
    val name : String,
    val token : String
)