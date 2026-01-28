package com.example.composetemplate.ui.screen.home.model

sealed class HomeEvent {
    data class ChangeTheme(val isDark: Boolean) : HomeEvent()
}