package com.example.projecttemplate.core.di

import com.example.projecttemplate.data.remote.service.login.LoginService
import com.example.projecttemplate.data.remote.service.register.RegisterService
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
    fun provideRegisterService(retrofit: Retrofit): RegisterService{
        return retrofit.create(RegisterService::class.java)
    }

    @Provides
    @Singleton
    fun provideLoginService(retrofit: Retrofit): LoginService{
        return retrofit.create(LoginService::class.java)
    }
}