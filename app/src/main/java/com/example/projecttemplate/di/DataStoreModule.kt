package com.example.projecttemplate.di

import android.content.Context
import com.example.projecttemplate.data.data_store.proto.ProtoDataStoreExtensions
import com.example.projecttemplate.data.data_store.preferences.GenDataStoreManager
import com.example.projecttemplate.data.repository.LocalUserPrefsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    fun provideDataStoreManager(
        @ApplicationContext context: Context
    ): GenDataStoreManager = GenDataStoreManager(context)

    @Provides
    @Singleton
    fun provideUserPrefsRepository(
        local: ProtoDataStoreExtensions
    ): LocalUserPrefsRepository = LocalUserPrefsRepository(local)
}