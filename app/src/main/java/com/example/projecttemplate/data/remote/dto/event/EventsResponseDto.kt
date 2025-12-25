package com.example.projecttemplate.data.remote.dto.event

import kotlinx.serialization.Serializable

@Serializable
data class EventsResponseDto(
    val items: List<EventDto>,
    val page: Int,
    val pageSize: Int,
    val totalCount: Int
)
