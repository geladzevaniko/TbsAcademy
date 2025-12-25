package com.example.projecttemplate.presentation.screen.my_events


data class MyEventsState (
    val isLoading: Boolean = false,
    val error: String? = null,
    val eventsDateList: List<String> = emptyList(),
)