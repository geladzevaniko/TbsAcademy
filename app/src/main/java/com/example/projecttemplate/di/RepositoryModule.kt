package com.example.projecttemplate.di

import com.example.projecttemplate.data.local.room.StoryLocalDataSource
import com.example.projecttemplate.data.remote.StoryRemoteDataSource
import com.example.projecttemplate.data.repository.StoryRepositoryImpl
import com.example.projecttemplate.data.repository.local.story.StoryLocalDataSourceImpl
import com.example.projecttemplate.data.repository.remote.story.StoryRemoteDataSourceImpl
import com.example.projecttemplate.domain.repository.StoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindStoryRepository(
        impl: StoryRepositoryImpl
    ) : StoryRepository


    @Binds
    @Singleton
    abstract fun bindStoryLocalDataSource(
        impl: StoryLocalDataSourceImpl
    ) : StoryLocalDataSource

    @Binds
    @Singleton
    abstract fun bindStoryRemoteDataSource(
        impl: StoryRemoteDataSourceImpl
    ) : StoryRemoteDataSource
}