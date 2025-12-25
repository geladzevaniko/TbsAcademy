package com.example.projecttemplate.data.remote.dto.register

import kotlinx.serialization.Serializable

@Serializable
data class PreregisterDto (
    val phoneNumber : String
)