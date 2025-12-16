package com.example.projecttemplate.presentation.screen.new_habit

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.use_case.habit.AddHabitUseCase
import com.example.projecttemplate.domain.use_case.user.GetCurrentUserUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import com.example.projecttemplate.presentation.screen.new_habit.mapper.toDomain
import com.example.projecttemplate.presentation.screen.new_habit.model.AddHabitModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewHabitViewModel @Inject constructor(
    private val addHabitUseCase: AddHabitUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase
) : BaseViewModel<NewHabitState, NewHabitSideEffect>(NewHabitState()){


    fun onEvent(event: NewHabitEvent){
        when(event){
            is NewHabitEvent.AddHabit -> addHabit(event.newHabit)
            NewHabitEvent.LoadUser -> loadUser()
        }
    }

    private fun addHabit(habit: AddHabitModel){
        viewModelScope.launch {
            addHabitUseCase(habit.toDomain())
        }
    }

    private fun loadUser(){
        val user = getCurrentUserUseCase()
        user?.let {
            updateState { it.copy(user = user.toPresentation()) }
        }
    }
}