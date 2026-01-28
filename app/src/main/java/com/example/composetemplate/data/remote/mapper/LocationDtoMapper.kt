package com.example.composetemplate.data.remote.mapper

import com.example.composetemplate.data.remote.dto.LocationDto
import com.example.composetemplate.domain.model.Location

fun LocationDto.toDomain() =
    Location(
        id = id,
        location = location,
        altitudeM = altitudeM,
        title = title,
        image = image,
        stars = stars,
        price = price
    )

fun List<LocationDto>.toDomain() = this.map { it.toDomain() }