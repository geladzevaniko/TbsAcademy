package com.example.composetemplate.di

import com.example.composetemplate.data.repository.ChatRepositoryImpl
import com.example.composetemplate.domain.repository.ChatRepository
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
    abstract fun bindRepository(
        impl: ChatRepositoryImpl
    ) : ChatRepository
}