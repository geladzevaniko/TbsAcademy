package com.example.projecttemplate.presentation.screen.map

sealed class MapEvent {
    data object FetchUserLocation : MapEvent()
    data object GetPlaces : MapEvent()
}