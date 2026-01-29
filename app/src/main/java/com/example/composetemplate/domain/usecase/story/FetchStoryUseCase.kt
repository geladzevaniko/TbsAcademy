package com.example.composetemplate.domain.usecase.story

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.story.Story
import com.example.composetemplate.domain.repository.story.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchStoryUseCase @Inject constructor(
    private val repository: StoryRepository
) {
    suspend operator fun invoke(): Flow<Resource<List<Story>>>{
        return repository.fetchStory()
    }
}