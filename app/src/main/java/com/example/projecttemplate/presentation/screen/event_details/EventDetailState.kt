package com.example.projecttemplate.presentation.screen.event_details

import com.example.projecttemplate.presentation.screen.home.model.event.EventModel

data class EventDetailState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val event: EventModel? = null,
)