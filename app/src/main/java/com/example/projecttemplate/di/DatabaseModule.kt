package com.example.projecttemplate.di

import android.content.Context
import androidx.room.Room
import com.example.projecttemplate.data.local.room.AppDatabase
import com.example.projecttemplate.data.local.room.dao.habit.HabitDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context)
            : AppDatabase = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "app_database"
    )
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideUsersDao(db: AppDatabase): HabitDao = db.habitDao()
}