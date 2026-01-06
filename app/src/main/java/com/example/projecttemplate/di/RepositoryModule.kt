package com.example.projecttemplate.di

import com.example.projecttemplate.data.repository.users.LocalUserProtoRepositoryImpl
import com.example.projecttemplate.data.repository.login.LoginRepositoryImpl
import com.example.projecttemplate.data.repository.pushnotification.FcmRepositoryImpl
import com.example.projecttemplate.data.repository.register.RegisterRepositoryImpl
import com.example.projecttemplate.data.repository.usertoken.TokenPrefRepositoryImpl
import com.example.projecttemplate.data.repository.users.UsersRepositoryImpl
import com.example.projecttemplate.domain.repository.login.LocalUserProtoRepository
import com.example.projecttemplate.domain.repository.login.LoginRepository
import com.example.projecttemplate.domain.repository.pushnotification.FcmRepository
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import com.example.projecttemplate.domain.repository.usertoken.TokenPrefRepository
import com.example.projecttemplate.domain.repository.users.UserRepository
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

    @Binds
    @Singleton
    abstract fun bindFcmRepository(
        impl: FcmRepositoryImpl
    ) : FcmRepository
}