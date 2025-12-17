package com.example.projecttemplate.domain.repository.habit

import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.habit.AddHabit
import com.example.projecttemplate.domain.model.habit.GetHabit
import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    fun getHabits(): Flow<Resource<List<GetHabit>>>
    suspend fun addHabit(habit: AddHabit)

    suspend fun syncUnsyncedHabits()

    suspend fun updateHabit(habit: GetHabit)
    suspend fun deleteHabit(habit: String)

    suspend fun clearHabit()
}
