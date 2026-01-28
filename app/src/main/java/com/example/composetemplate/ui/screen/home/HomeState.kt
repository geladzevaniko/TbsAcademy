package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.ui.screen.home.model.LocationModel

data class HomeState (
    val isLoading : Boolean = false,
    val isDark : Boolean = false,
    val error : String? = null,
    val locationList : List<LocationModel> = emptyList(),
)