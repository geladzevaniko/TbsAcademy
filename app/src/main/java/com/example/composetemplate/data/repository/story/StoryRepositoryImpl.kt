package com.example.composetemplate.data.repository.story

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.mapper.story.toDomain
import com.example.composetemplate.data.remote.service.story.StoryService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.story.Story
import com.example.composetemplate.domain.repository.story.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StoryRepositoryImpl @Inject constructor(
    private val service: StoryService,
    private val handleResponse: HandleResponse
) : StoryRepository{

    override suspend fun fetchStory(): Flow<Resource<List<Story>>> {
        return handleResponse.safeApiCall {
            service.fetchStory()
        }.asResource { it.toDomain() }
    }
}