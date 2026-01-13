package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.repository.UploadImgRepositoryImpl
import com.example.projecttemplate.domain.repository.UploadImgRepository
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
    abstract fun bindUploadImgRepository(
        impl: UploadImgRepositoryImpl
    ) : UploadImgRepository
}