package com.example.projecttemplate.presentation.navigation_viewmodel

import androidx.navigation.NavOptionsBuilder

sealed interface NavigationAction {
    data class Navigate(
        val  destination: Destination,
        val navOptions: NavOptionsBuilder.() -> Unit
    ): NavigationAction

    data object NavigateUp: NavigationAction
}