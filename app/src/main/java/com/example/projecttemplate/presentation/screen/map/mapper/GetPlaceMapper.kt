package com.example.projecttemplate.presentation.screen.map.mapper

import com.example.projecttemplate.domain.model.place.GetPlace
import com.example.projecttemplate.presentation.screen.map.model.PlaceModel

fun GetPlace.toPresentation() = PlaceModel(
    id = id,
    title = title,
    description = description,
    latitude = latitude,
    longitude = longitude,
    imageUrl = imageUrl
)

fun List<GetPlace>.toPresentation(): List<PlaceModel> = map { it.toPresentation() }

