package com.example.composetemplate.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationDto (
    val id: Int,
    val location: String,
    @SerialName("altitude_m")
    val altitudeM: Int,
    val title: String,
    val image: String?,
    val stars: Int,
    val price: Int,
)