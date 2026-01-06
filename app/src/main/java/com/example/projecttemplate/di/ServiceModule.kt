package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.service.auth.LoginService
import com.example.projecttemplate.data.remote.service.auth.RegisterService
import com.example.projecttemplate.data.remote.service.users.UsersService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Provides
    fun provideLoginService(retrofit: Retrofit): LoginService{
        return retrofit.create(LoginService::class.java)
    }

    @Provides
    fun provideRegisterService(retrofit: Retrofit): RegisterService{
        return retrofit.create(RegisterService::class.java)
    }

    @Provides
    fun provideUsersService(retrofit: Retrofit): UsersService{
        return retrofit.create(UsersService::class.java)
    }
}