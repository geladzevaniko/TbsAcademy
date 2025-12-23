package com.example.projecttemplate.presentation.screen.event_details

sealed class EventDetailEvent {
    data class LoadEventDetails(val eventId: Int) : EventDetailEvent()
}