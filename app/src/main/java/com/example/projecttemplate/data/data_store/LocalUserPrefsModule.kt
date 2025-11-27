package com.example.projecttemplate.data.data_store

import com.example.projecttemplate.data.repository.LocalUserPrefsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalUserPrefsModule {
    @Provides
    @Singleton
    fun provideUserPrefsRepository(
        local: ProtoDataStoreExtensions
    ): LocalUserPrefsRepository = LocalUserPrefsRepository(local)
}