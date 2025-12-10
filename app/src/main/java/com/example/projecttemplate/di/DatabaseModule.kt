package com.example.projecttemplate.di

import android.content.Context
import androidx.room.Room
import com.example.projecttemplate.data.local.room.AppDatabase
import com.example.projecttemplate.data.local.room.dao.PostDao
import com.example.projecttemplate.data.local.room.dao.StoryDao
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
    fun provideStoryDao(db: AppDatabase): StoryDao = db.storyDao()

    @Provides
    @Singleton
    fun providePostDao(db: AppDatabase): PostDao = db.postDao()
}