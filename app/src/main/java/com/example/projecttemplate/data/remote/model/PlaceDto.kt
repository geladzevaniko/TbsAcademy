package com.example.projecttemplate.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class PlaceDto(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String
)