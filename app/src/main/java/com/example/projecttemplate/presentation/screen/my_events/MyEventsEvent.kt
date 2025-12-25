package com.example.projecttemplate.presentation.screen.my_events

sealed class MyEventsEvent {
    data object GetEventsDate : MyEventsEvent()
}