package com.example.projecttemplate.data.repository.remote.story

import com.example.projecttemplate.data.remote.source.StoryRemoteDataSource
import com.example.projecttemplate.data.remote.model.story.StoryDto
import com.example.projecttemplate.data.remote.service.story.StoryService
import javax.inject.Inject

class StoryRemoteDataSourceImpl @Inject constructor(
    private val service: StoryService
) : StoryRemoteDataSource{
    override suspend fun getStory(): List<StoryDto> {
        val response = service.getStory()
        return if(response.isSuccessful){
            response.body() ?: emptyList()
        }else{
            throw Exception("${response.code()}")
        }
    }
}