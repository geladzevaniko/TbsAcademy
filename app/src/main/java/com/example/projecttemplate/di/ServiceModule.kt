package com.example.projecttemplate.di

import com.example.projecttemplate.data.remote.service.event.EventService
import com.example.projecttemplate.data.remote.service.login.LoginService
import com.example.projecttemplate.data.remote.service.register.PreregisterService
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
    fun provideEventService(retrofit: Retrofit): EventService{
        return retrofit.create(EventService::class.java)
    }

    @Provides
    @Singleton
    fun provideLoginService(retrofit: Retrofit): LoginService{
        return retrofit.create(LoginService::class.java)
    }

    @Provides
    @Singleton
    fun provideRegisterService(retrofit: Retrofit): RegisterService{
        return retrofit.create(RegisterService::class.java)
    }

    @Provides
    @Singleton
    fun providePreregisterService(retrofit: Retrofit): PreregisterService{
        return retrofit.create(PreregisterService::class.java)
    }
}
