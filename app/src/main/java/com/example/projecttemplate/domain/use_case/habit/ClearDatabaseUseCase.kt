package com.example.projecttemplate.domain.use_case.habit

import com.example.projecttemplate.domain.repository.habit.HabitRepository
import javax.inject.Inject

class ClearDatabaseUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(){
        repository.clearHabit()
    }
}