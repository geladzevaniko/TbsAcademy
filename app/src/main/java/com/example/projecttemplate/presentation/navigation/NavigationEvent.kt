package com.example.projecttemplate.presentation.navigation


sealed interface NavigationEvent {
    data object ToLogin : NavigationEvent
    data object ToHome : NavigationEvent
}