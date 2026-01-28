package com.example.composetemplate.ui.screen.home.mapper

import com.example.composetemplate.domain.model.Location
import com.example.composetemplate.ui.screen.home.model.LocationModel

fun Location.toPresentation() =
    LocationModel(
        id = id,
        location = location,
        altitudeM = altitudeM.toString(),
        title = title,
        image = image,
        stars = stars,
        price = "$".plus(price)
    )

fun List<Location>.toPresentation() = this.map { it.toPresentation() }
