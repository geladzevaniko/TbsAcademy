package com.example.projecttemplate.data.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projecttemplate.data.local.room.dao.habit.HabitDao
import com.example.projecttemplate.data.local.room.model.habit.HabitEntity


@Database(
    entities = [HabitEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
}