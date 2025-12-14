package com.example.projecttemplate.di

import com.example.projecttemplate.domain.repository.location.LocationDataSource
import com.example.projecttemplate.domain.system.location.LocationService
import com.example.projecttemplate.freamwork.location.AndroidLocationService
import com.example.projecttemplate.freamwork.location.AndroidLocationDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindLocationService(
        impl: AndroidLocationService
    ) : LocationService

    @Binds
    @Singleton
    abstract fun bindLocationDataSource(
        impl: AndroidLocationDataSource
    ) : LocationDataSource
}