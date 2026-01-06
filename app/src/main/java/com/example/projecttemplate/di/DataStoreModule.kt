package com.example.projecttemplate.di

import android.content.Context
import com.example.projecttemplate.data.local.proto.ProtoDataStoreExtensions
import com.example.projecttemplate.data.local.preferences.DataStoreManager
import com.example.projecttemplate.data.repository.users.LocalUserProtoRepositoryImpl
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
    ): DataStoreManager = DataStoreManager(context)

    @Provides
    @Singleton
    fun provideUserPrefsRepository(
        local: ProtoDataStoreExtensions
    ): LocalUserProtoRepositoryImpl = LocalUserProtoRepositoryImpl(local)
}