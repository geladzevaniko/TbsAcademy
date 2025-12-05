package com.example.projecttemplate.domain.model


data class GetLocation (
    val location: String,
    val altitudeM: Int,
    val title: String,
    val image: String?,
    val stars: Int,
)