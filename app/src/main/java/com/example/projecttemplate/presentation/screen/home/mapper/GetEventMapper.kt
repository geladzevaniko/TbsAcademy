package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.event.GetEvent
import com.example.projecttemplate.presentation.screen.home.model.EventModel


fun GetEvent.toPresentation() = EventModel(
    id = id,
    title = title,
    description = description,
    startsAt = startsAt,
    endsAt = endsAt,
    imageUrl = imageUrl,
    location = location,
    eventTypeId = eventTypeId,
    eventTypeName = eventTypeName,
    myStatus = myStatus,
    totalRegistered = totalRegistered,
    spotsLeft = spotsLeft,
    capacity = capacity
)

fun List<GetEvent>.toPresentation() = this.map { it.toPresentation() }
