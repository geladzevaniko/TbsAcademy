package com.example.projecttemplate.di

import com.example.projecttemplate.data.repository.event.EventRepositoryImpl
import com.example.projecttemplate.data.repository.login.LoginRepositoryImpl
import com.example.projecttemplate.data.repository.register.PreregisterRepositoryImpl
import com.example.projecttemplate.data.repository.register.RegisterRepositoryImpl
import com.example.projecttemplate.domain.repository.event.EventRepository
import com.example.projecttemplate.domain.repository.login.LoginRepository
import com.example.projecttemplate.domain.repository.register.PreregisterRepository
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindEventRepository(
        impl: EventRepositoryImpl
    ) : EventRepository

    @Singleton
    @Binds
    abstract fun bindLoginRepository(
        impl: LoginRepositoryImpl
    ) : LoginRepository

    @Singleton
    @Binds
    abstract fun bindRegisterRepository(
        impl: RegisterRepositoryImpl
    ) : RegisterRepository

    @Singleton
    @Binds
    abstract fun bindPreregisterRepository(
        impl: PreregisterRepositoryImpl
    ) : PreregisterRepository
}