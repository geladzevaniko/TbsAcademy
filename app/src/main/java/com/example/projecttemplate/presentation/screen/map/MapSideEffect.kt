package com.example.projecttemplate.presentation.screen.map

sealed interface MapSideEffect {
    data class ShowUserLocation(
        val latitude: Double,
        val longitude: Double
    ) : MapSideEffect
}
