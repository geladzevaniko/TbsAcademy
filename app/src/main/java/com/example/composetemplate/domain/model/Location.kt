package com.example.composetemplate.domain.model

data class Location (
    val id: Int,
    val location: String,
    val altitudeM: Int,
    val title: String,
    val image: String?,
    val stars: Int,
    val price: Int,
)