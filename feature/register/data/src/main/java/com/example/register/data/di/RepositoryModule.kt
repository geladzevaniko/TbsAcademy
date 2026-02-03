package com.example.register.data.di

import com.example.register.data.remote.repository.FieldRepositoryImpl
import com.example.register.domain.repository.FieldRepository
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
    abstract fun bindFieldRepository(
        impl: FieldRepositoryImpl
    ) : FieldRepository
}