package com.example.composetemplate.ui.screen.home.model

data class LocationModel (
    val id: Int,
    val location: String,
    val altitudeM: String,
    val title: String,
    val image: String?,
    val stars: Int,
    val price: String,
)