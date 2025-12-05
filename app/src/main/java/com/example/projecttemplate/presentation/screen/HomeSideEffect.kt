package com.example.projecttemplate.presentation.screen


sealed interface HomeSideEffect {
    data class ShowError(val errorMessage: String) : HomeSideEffect
}