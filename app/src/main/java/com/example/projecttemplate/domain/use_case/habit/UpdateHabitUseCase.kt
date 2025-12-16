package com.example.projecttemplate.domain.use_case.habit

import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import javax.inject.Inject

class UpdateHabitUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: GetHabit){
        repository.updateHabit(habit)
    }
}