package com.example.homework33.di

import com.example.homework33.data.remote.repository.category.CategoryRepositoryImpl
import com.example.homework33.data.remote.repository.product.ProductRepositoryImpl
import com.example.homework33.domain.repository.category.CategoryRepository
import com.example.homework33.domain.repository.product.ProductRepository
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
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ) : ProductRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ) : CategoryRepository
}