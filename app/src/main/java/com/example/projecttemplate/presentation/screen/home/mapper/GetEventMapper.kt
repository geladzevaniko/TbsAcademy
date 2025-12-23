package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.event.GetEvent
import com.example.projecttemplate.presentation.screen.home.model.event.EventModel
import com.example.projecttemplate.presentation.util.parseEventDate


fun GetEvent.toPresentation(): EventModel {
    val startDate = parseEventDate(startsAt)
    val endDate = parseEventDate(endsAt)

    return EventModel(
        id = id,
        title = title,
        description = description,
        startsAt = startDate.time,
        endsAt = endDate.time,
        imageUrl = imageUrl,
        location = location,
        eventTypeId = eventTypeId,
        eventTypeName = eventTypeName,
        myStatus = myStatus,
        totalRegistered = totalRegistered,
        spotsLeft = spotsLeft,
        capacity = capacity,
        month = startDate.month,
        day = startDate.day,
        year = startDate.year,
    )
}

fun List<GetEvent>.toPresentation() = this.map { it.toPresentation() }
