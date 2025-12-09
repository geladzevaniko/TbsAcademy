package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetStory
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    suspend fun getStory(): Flow<Resource<List<GetStory>>>
}