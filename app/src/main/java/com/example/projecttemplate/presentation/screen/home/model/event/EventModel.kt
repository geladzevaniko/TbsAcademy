package com.example.projecttemplate.presentation.screen.home.model.event

data class EventModel (
    val id: Int,
    val title: String,
    val description: String?,
    val startsAt: String,
    val endsAt: String,
    val imageUrl: String?,
    val location: String,
    val eventTypeId: Int,
    val eventTypeName: String,
    val myStatus: String?,
    val totalRegistered: Int,
    val spotsLeft: Int,
    val capacity: String,
    val month: String,
    val day: String,
    val year: String,
)