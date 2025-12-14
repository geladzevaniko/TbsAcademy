package com.example.projecttemplate.di

import com.example.projecttemplate.data.repository.PlaceRepositoryImpl
import com.example.projecttemplate.domain.repository.place.PlaceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{

    @Binds
    @Singleton
    abstract fun bindPlaceRepository(
        impl: PlaceRepositoryImpl
    ) : PlaceRepository
}