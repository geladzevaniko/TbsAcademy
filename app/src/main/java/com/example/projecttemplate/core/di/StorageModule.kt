package com.example.projecttemplate.core.di

import com.example.projecttemplate.core.storage.datastore.DataStoreKeyValueStorage
import com.example.projecttemplate.core.storage.datastore.KeyValueStorage
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class StorageModule {

    @Binds
    @Singleton
    abstract fun bindKeyValueStorage(
        impl: DataStoreKeyValueStorage
    ): KeyValueStorage
}