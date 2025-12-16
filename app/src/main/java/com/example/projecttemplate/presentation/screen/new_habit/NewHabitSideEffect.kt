package com.example.projecttemplate.presentation.screen.new_habit

import androidx.annotation.StringRes

sealed interface NewHabitSideEffect {
    data object NavigateToHome : NewHabitSideEffect
    data class ShowErrorMessage(@StringRes val messageRes: Int) : NewHabitSideEffect
}