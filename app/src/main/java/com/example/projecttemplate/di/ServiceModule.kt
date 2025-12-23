package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.service.event.EventService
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
    fun provideEventService(retrofit: Retrofit): EventService{
        return retrofit.create(EventService::class.java)
    }
}
