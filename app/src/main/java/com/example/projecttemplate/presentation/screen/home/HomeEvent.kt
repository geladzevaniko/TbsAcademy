package com.example.projecttemplate.presentation.screen.home

sealed class HomeEvent {
    data object LoadLocations : HomeEvent()
}