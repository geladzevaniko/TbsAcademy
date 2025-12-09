package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.StoryModel


data class HomeState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val locationList: List<StoryModel> = emptyList()
)