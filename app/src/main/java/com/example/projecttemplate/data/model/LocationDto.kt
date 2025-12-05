package com.example.projecttemplate.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationDto (
    val location: String,
    @SerialName("altitude_m")
    val altitudeM: Int,
    val title: String,
    val image: String?,
    val stars: Int,
)