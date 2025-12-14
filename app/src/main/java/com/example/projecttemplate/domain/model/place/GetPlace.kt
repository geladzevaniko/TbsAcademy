package com.example.projecttemplate.domain.model.place

data class GetPlace(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String
)