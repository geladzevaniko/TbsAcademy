package com.example.composetemplate.ui.screen.detail

sealed interface DetailSideEffect {
    data object NavigateToHome: DetailSideEffect
}