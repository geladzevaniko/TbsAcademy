package com.example.homework33.di

import com.example.homework33.data.remote.service.category.CategoryService
import com.example.homework33.data.remote.service.product.ProductService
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
    fun provideProductService(retrofit: Retrofit) : ProductService {
        return retrofit.create(ProductService::class.java)
    }

    @Provides
    @Singleton
    fun provideCategoryService(retrofit: Retrofit) : CategoryService {
        return retrofit.create(CategoryService::class.java)
    }
}