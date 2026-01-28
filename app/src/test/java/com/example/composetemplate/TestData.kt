package com.example.composetemplate

import com.example.composetemplate.domain.model.Location

object TestData {
    fun fakeLocationList(): List<Location> = listOf(
        Location(
            id = 2,
            location = "Kazbegi, Georgia",
            altitudeM = 1744,
            title = "Kazbegi, Georgia",
            image = "image",
            stars = 7,
            price = 110
        )
    )
}