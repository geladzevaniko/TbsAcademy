package com.example.projecttemplate.presentation.screen.home

sealed class HomeEvent {
    data object LoadInformation : HomeEvent()
    data object Logout : HomeEvent()
}