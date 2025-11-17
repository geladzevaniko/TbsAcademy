package com.example.projecttemplate.presentation.navigation

sealed class NavigationEvent {
    data object ToLogin : NavigationEvent()
    data object ToHome : NavigationEvent()
}