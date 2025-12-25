package com.example.projecttemplate.data.remote.dto.event

import kotlinx.serialization.Serializable

@Serializable
data class EventDto(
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
    val capacity: Int,
    val capacityAvailability: String
)
