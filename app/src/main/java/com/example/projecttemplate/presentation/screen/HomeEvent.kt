package com.example.projecttemplate.presentation.screen

sealed class HomeEvent {
    data object LoadLocations : HomeEvent()
}