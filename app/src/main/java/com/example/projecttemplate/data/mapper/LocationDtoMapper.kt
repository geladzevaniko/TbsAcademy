package com.example.projecttemplate.data.mapper

import com.example.projecttemplate.data.model.LocationDto
import com.example.projecttemplate.domain.model.GetLocation

fun LocationDto.toDomain() : GetLocation{
    return GetLocation(
        location = location,
        altitudeM = altitudeM,
        title = title,
        image = image,
        stars = stars
    )
}