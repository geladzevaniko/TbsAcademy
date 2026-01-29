package com.example.composetemplate.data.remote.service.story

import com.example.composetemplate.data.remote.EndpointConst.STORY_ENDPOINT
import com.example.composetemplate.data.remote.dto.story.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoryService {
    @GET(STORY_ENDPOINT)
    suspend fun fetchStory(): Response<List<StoryDto>>
}