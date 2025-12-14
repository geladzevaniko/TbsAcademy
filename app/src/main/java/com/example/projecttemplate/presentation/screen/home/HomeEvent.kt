package com.example.projecttemplate.presentation.screen.home

sealed class HomeEvent {
    data object LoadHabits : HomeEvent()
    data object Logout : HomeEvent()
}