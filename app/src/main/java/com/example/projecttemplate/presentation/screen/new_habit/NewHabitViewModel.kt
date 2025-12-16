package com.example.projecttemplate.presentation.screen.new_habit

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.R
import com.example.projecttemplate.domain.use_case.habit.AddHabitUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.new_habit.mapper.toDomain
import com.example.projecttemplate.presentation.screen.new_habit.model.AddHabitModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewHabitViewModel @Inject constructor(
    private val addHabitUseCase: AddHabitUseCase,
) : BaseViewModel<NewHabitState, NewHabitSideEffect>(NewHabitState()){


    fun onEvent(event: NewHabitEvent){
        when(event){
            is NewHabitEvent.AddHabit -> addHabit(event.newHabit)
        }
    }

    private fun addHabit(habit: AddHabitModel){
        if (validation(habit)){
            viewModelScope.launch {
                addHabitUseCase(habit.toDomain())
                sendSideEffect(NewHabitSideEffect.NavigateToHome)
            }
        }
    }

    private fun validation(habit: AddHabitModel) : Boolean = with(habit){
        return if (title.isEmpty()){
            sendSideEffect(NewHabitSideEffect.ShowErrorMessage(R.string.error_empty_field))
            false
        }else{
            true
        }
    }

}