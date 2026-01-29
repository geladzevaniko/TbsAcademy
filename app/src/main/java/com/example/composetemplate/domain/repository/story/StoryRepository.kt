package com.example.composetemplate.domain.repository.story

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.story.Story
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    suspend fun fetchStory(): Flow<Resource<List<Story>>>
}