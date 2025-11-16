package com.example.projecttemplate.presentation.navigation_viewmodel

sealed class NavigationEvent {
    data object ToLogin : NavigationEvent()
    data object ToRegister : NavigationEvent()

    data object ToHome : NavigationEvent()

    data object ToProfile : NavigationEvent()

}