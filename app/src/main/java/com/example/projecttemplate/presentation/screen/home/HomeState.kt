package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.EventModel

data class HomeState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val eventList: List<EventModel> = emptyList()
)