package com.example.projecttemplate.di

import com.example.projecttemplate.data.local.UsersLocalDataSource
import com.example.projecttemplate.data.remote.UsersRemoteDataSource
import com.example.projecttemplate.data.repostory.UsersLocalDataSourceImpl
import com.example.projecttemplate.data.repostory.UsersRemoteDataSourceImpl
import com.example.projecttemplate.data.repostory.UsersRepositoryImpl
import com.example.projecttemplate.domain.repository.UserRepository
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
    abstract fun bindUserRepository(
        impl: UsersRepositoryImpl
    ) : UserRepository

    @Binds
    @Singleton
    abstract fun bindUsersLocalDataSource(
        impl: UsersLocalDataSourceImpl
    ) : UsersLocalDataSource

    @Binds
    @Singleton
    abstract fun bindUsersRemoteDataSource(
        impl: UsersRemoteDataSourceImpl
    ) : UsersRemoteDataSource
}