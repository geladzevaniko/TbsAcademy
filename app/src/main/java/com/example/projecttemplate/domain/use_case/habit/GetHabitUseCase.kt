package com.example.projecttemplate.domain.use_case.habit

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.habit.GetHabit
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHabitUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    operator fun invoke(): Flow<Resource<List<GetHabit>>>{
        return repository.getHabits()
    }
}