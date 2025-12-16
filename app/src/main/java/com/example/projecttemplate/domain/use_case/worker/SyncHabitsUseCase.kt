package com.example.projecttemplate.domain.use_case.worker

import com.example.projecttemplate.domain.repository.habit.HabitRepository
import javax.inject.Inject

class SyncHabitsUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke() {
        repository.syncUnsyncedHabits()
    }
}
