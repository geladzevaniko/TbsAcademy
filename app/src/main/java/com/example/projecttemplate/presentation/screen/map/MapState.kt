package com.example.projecttemplate.presentation.screen.map

import com.example.projecttemplate.presentation.screen.map.model.PlaceModel

data class MapState (
    val loader: Boolean = false,
    val error: String? = null,
    val placesList : List<PlaceModel> = emptyList()
)