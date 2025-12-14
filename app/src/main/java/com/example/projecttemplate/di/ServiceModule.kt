package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.service.PlaceService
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
    fun providePlaceService(retrofit: Retrofit): PlaceService{
        return retrofit.create(PlaceService::class.java)
    }
}