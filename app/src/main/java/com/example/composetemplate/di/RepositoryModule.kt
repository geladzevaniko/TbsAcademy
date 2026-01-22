package com.example.composetemplate.di

import com.example.composetemplate.data.repository.OrderRepositoryImpl
import com.example.composetemplate.domain.repository.order.OrderRepository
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
    abstract fun bindOrderRepository(
        impl: OrderRepositoryImpl
    ) : OrderRepository
}