package com.example.composetemplate.di

import com.example.composetemplate.data.remote.service.LocationService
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
    fun provideCategoryService(retrofit: Retrofit) : LocationService{
        return retrofit.create(LocationService::class.java)
    }
}