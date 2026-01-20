package com.example.homework33.di

import com.example.homework33.data.remote.repository.login.LoginRepositoryImpl
import com.example.homework33.data.remote.repository.register.RegisterRepositoryImpl
import com.example.homework33.domain.repository.login.LoginRepository
import com.example.homework33.domain.repository.register.RegisterRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideRegisterRepository(firebaseAuth: FirebaseAuth): RegisterRepository {
        return RegisterRepositoryImpl(firebaseAuth)
    }

    @Provides
    @Singleton
    fun provideLoginRepository(firebaseAuth: FirebaseAuth): LoginRepository {
        return LoginRepositoryImpl(firebaseAuth)
    }
}