package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.HabitModel

data class HomeState (
    val loader: Boolean = false,
    val error: String? = null,
    val habitList: List<HabitModel> = emptyList()
)