package com.example.projecttemplate.presentation.screen.home

sealed class HomeEvent {
    data object LoadStory : HomeEvent()
    data object LoadPost : HomeEvent()
}