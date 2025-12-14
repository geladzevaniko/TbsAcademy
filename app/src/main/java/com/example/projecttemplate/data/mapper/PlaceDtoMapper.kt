package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.remote.model.PlaceDto
import com.example.projecttemplate.domain.model.place.GetPlace


fun PlaceDto.toDomain() = GetPlace(
    id = id,
    title = title,
    description = description,
    latitude = latitude,
    longitude = longitude,
    imageUrl = imageUrl
)

fun List<PlaceDto>.toDomain(): List<GetPlace> = map { it.toDomain() }
