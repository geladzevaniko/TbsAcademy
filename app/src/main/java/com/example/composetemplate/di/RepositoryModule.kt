package com.example.composetemplate.di

import com.example.composetemplate.data.repository.post.PostRepositoryImpl
import com.example.composetemplate.data.repository.story.StoryRepositoryImpl
import com.example.composetemplate.domain.repository.post.PostRepository
import com.example.composetemplate.domain.repository.story.StoryRepository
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
    abstract fun bindStoryRepository(
        impl: StoryRepositoryImpl
    ) : StoryRepository

    @Binds
    @Singleton
    abstract fun bindPostRepository(
        impl: PostRepositoryImpl
    ) : PostRepository
}