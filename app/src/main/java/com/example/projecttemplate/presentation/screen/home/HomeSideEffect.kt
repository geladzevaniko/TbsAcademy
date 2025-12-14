package com.example.projecttemplate.presentation.screen.home

sealed interface HomeSideEffect {
    data object NavigateToLogin : HomeSideEffect
}