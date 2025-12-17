package com.example.projecttemplate.data.local.room.dao.habit

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habit ORDER BY created_at DESC")
    fun getHabits(): Flow<List<HabitEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabits(habit: HabitEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateSynced(habits: List<HabitEntity>)

    @Query("SELECT * FROM habit WHERE isSynced = 0")
    suspend fun getUnsyncedHabits(): List<HabitEntity>

    @Query("UPDATE habit SET is_active = 0, isSynced = 0")
    suspend fun resetAllHabits()

    @Update
    suspend fun updateHabit(habit: HabitEntity)

    @Query("DELETE FROM habit WHERE id = :habitId")
    suspend fun deleteHabit(habitId: String)

    @Query("DELETE FROM habit")
    suspend fun clear()
}
