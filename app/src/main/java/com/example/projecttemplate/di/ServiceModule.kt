package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.service.UsersService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Provides
    @Singleton
    fun provideUsersService(retrofit: Retrofit): UsersService{
        return retrofit.create(UsersService::class.java)
    }
}