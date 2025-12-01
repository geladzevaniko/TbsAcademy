package com.example.projecttemplate.di

import com.example.projecttemplate.data.repository.LocalUserProtoRepositoryImpl
import com.example.projecttemplate.data.repository.LoginRepositoryImpl
import com.example.projecttemplate.data.repository.RegisterRepositoryImpl
import com.example.projecttemplate.data.repository.TokenPrefRepositoryImpl
import com.example.projecttemplate.data.repository.UsersRepositoryImpl
import com.example.projecttemplate.domain.repository.LocalUserProtoRepository
import com.example.projecttemplate.domain.repository.LoginRepository
import com.example.projecttemplate.domain.repository.RegisterRepository
import com.example.projecttemplate.domain.repository.TokenPrefRepository
import com.example.projecttemplate.domain.repository.UserRepository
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
    abstract fun bindUserRepository(
        impl: UsersRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(
        impl: RegisterRepositoryImpl
    ): RegisterRepository

    @Binds
    @Singleton
    abstract fun bindLoginRepository(
        impl: LoginRepositoryImpl
    ) : LoginRepository

    @Binds
    @Singleton
    abstract fun bindTokenPrefRepository(
        impl: TokenPrefRepositoryImpl
    ) : TokenPrefRepository

    @Binds
    @Singleton
    abstract fun bindLocalUserRepository(
        impl: LocalUserProtoRepositoryImpl
    ) : LocalUserProtoRepository
}