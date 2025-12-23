package com.example.projecttemplate.di

import com.example.projecttemplate.data.repository.event.EventRepositoryImpl
import com.example.projecttemplate.domain.repository.event.EventRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindEventRepository(
        impl: EventRepositoryImpl
    ) : EventRepository
}