package com.example.projecttemplate.presentation.screen.new_habit

import com.example.projecttemplate.presentation.screen.new_habit.model.AddHabitModel

sealed class NewHabitEvent {
    data class AddHabit(val newHabit: AddHabitModel) : NewHabitEvent()
    data object LoadUser : NewHabitEvent()

}