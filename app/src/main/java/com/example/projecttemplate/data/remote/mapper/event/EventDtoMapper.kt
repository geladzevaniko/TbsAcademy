package com.example.projecttemplate.data.remote.mapper.event

import com.example.projecttemplate.data.remote.dto.event.EventDto
import com.example.projecttemplate.domain.model.event.GetEvent

fun EventDto.toDomain() =  GetEvent(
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
