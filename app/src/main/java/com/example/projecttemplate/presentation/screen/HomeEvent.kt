package com.example.projecttemplate.presentation.screen

sealed class HomeEvent {
    data object GetUsers : HomeEvent()
    data object DeleteUsers : HomeEvent()
}