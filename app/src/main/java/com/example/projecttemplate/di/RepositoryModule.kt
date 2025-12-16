package com.example.projecttemplate.di

import com.example.projecttemplate.core.storage.datastore.DataStoreKeyValueStorage
import com.example.projecttemplate.core.storage.datastore.KeyValueStorage
import com.example.projecttemplate.data.repository.habit.HabitRepositoryImpl
import com.example.projecttemplate.data.repository.login.LoginRepositoryImpl
import com.example.projecttemplate.data.repository.user.UserRepositoryImpl
import com.example.projecttemplate.data.repository.logout.LogoutRepositoryImpl
import com.example.projecttemplate.data.repository.register.RegisterRepositoryImpl
import com.example.projecttemplate.data.repository.session.SessionRepositoryImpl
import com.example.projecttemplate.domain.repository.habit.HabitRepository
import com.example.projecttemplate.domain.repository.login.LoginRepository
import com.example.projecttemplate.domain.repository.user.UserRepository
import com.example.projecttemplate.domain.repository.logout.LogoutRepository
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import com.example.projecttemplate.domain.repository.sesion.SessionRepository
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
    abstract fun bindRegisterRepository(
        impl: RegisterRepositoryImpl
    ) : RegisterRepository

    @Binds
    @Singleton
    abstract fun bindLoginRepository(
        impl: LoginRepositoryImpl
    ) : LoginRepository

    @Binds
    @Singleton
    abstract fun bindSessionRepository(
        impl: SessionRepositoryImpl
    ) : SessionRepository

    @Binds
    @Singleton
    abstract fun bindHabitRepository(
        impl: HabitRepositoryImpl
    ) : HabitRepository

    @Binds
    @Singleton
    abstract fun bindLogoutRepository(
        impl: LogoutRepositoryImpl
    ) : LogoutRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ) : UserRepository
}