package com.example.projecttemplate.presentation.screen.map.model

data class PlaceModel(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String
)