package com.example.projecttemplate.domain.use_case.habit

import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import javax.inject.Inject

class AddHabitUseCase @Inject constructor(
    private val repository: HabitRepository
){
    suspend operator fun invoke(habit: AddHabit){
        repository.addHabit(habit)
    }
}