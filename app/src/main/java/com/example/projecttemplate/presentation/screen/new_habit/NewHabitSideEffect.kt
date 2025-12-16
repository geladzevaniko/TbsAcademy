package com.example.projecttemplate.presentation.screen.new_habit

sealed interface NewHabitSideEffect {
    data object NavigateToHome : NewHabitSideEffect
}