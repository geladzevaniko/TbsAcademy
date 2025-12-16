package com.example.projecttemplate.presentation.screen.new_habit

import com.example.projecttemplate.presentation.screen.home.model.HabitModel
import com.example.projecttemplate.presentation.screen.home.model.UserModel


data class NewHabitState (
    val loader: Boolean = false,
    val error: String? = null,
    val habitList: List<HabitModel> = emptyList(),
    val user: UserModel? = null
)