package com.example.projecttemplate.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projecttemplate.data.local.dao.UsersDao
import com.example.projecttemplate.data.local.entity.UsersEntity


@Database(
    entities = [UsersEntity::class],
    version = 2,
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun usersDao(): UsersDao
}