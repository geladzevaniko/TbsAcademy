package com.example.projecttemplate.domain.user_case

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetStory
import com.example.projecttemplate.domain.repository.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoryUseCase @Inject constructor(
    private val repository: StoryRepository
) {
    suspend operator fun invoke(): Flow<Resource<List<GetStory>>>{
        return repository.getStory()
    }
}