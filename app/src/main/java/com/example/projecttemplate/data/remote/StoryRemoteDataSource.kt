package com.example.projecttemplate.data.remote

import com.example.projecttemplate.data.remote.model.story.StoryDto

interface StoryRemoteDataSource {
    suspend fun getStory(): List<StoryDto>
}