package com.example.projecttemplate.presentation.screen


data class HomeState (
    val isLoading: Boolean = false,
    val users: List<UsersModel> = emptyList(),
    val error: String? = null,
)