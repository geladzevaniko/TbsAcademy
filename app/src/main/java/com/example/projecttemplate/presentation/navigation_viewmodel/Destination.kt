package com.example.projecttemplate.presentation.navigation_viewmodel

import kotlinx.serialization.Serializable

sealed interface Destination {
    @Serializable
    data object HomeGraph: Destination
    @Serializable
    data object AuthGraph: Destination
    @Serializable
    data object WelcomeScreen: Destination
    @Serializable
    data object LoginScreen: Destination
    @Serializable
    data object RegisterScreen: Destination
    @Serializable
    data object HomeScreen: Destination
    @Serializable
    data object ProfileScreen: Destination
}