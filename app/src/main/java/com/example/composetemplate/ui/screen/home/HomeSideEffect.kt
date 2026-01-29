package com.example.composetemplate.ui.screen.home

sealed interface HomeSideEffect {
    data class ShowSnackBar(val message: String) : HomeSideEffect
}