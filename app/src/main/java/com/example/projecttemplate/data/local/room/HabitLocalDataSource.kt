package com.example.projecttemplate.data.local.room

import com.example.projecttemplate.data.local.room.dao.habit.HabitDao
import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HabitLocalDataSource @Inject constructor(
    private val dao: HabitDao
) {

    fun observeHabits(): Flow<List<HabitEntity>> = dao.getHabits()

    suspend fun saveHabits(habits: List<HabitEntity>) {
        dao.insertHabits(habits)
    }

    suspend fun clear() {
        dao.clear()
    }
}