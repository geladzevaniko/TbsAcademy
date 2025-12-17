package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.HabitModel

sealed class HomeEvent {
    data object LoadInformation : HomeEvent()
    data object Logout : HomeEvent()
    data class CheckHabitAsDone(val habit: HabitModel) : HomeEvent()
    data class DeleteHabit(val habitId: String) : HomeEvent()
}