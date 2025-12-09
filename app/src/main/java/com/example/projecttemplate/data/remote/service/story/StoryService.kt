package com.example.projecttemplate.data.remote.service.story

import com.example.projecttemplate.data.remote.model.story.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoryService {
    @GET("0f76d541-3832-4a3c-927a-0593e060d6da")
    suspend fun getStory(): Response<List<StoryDto>>
}