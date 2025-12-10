package com.example.projecttemplate.data.local.room.source

import com.example.projecttemplate.data.local.room.entity.StoryEntity
import kotlinx.coroutines.flow.Flow

interface StoryLocalDataSource {

    suspend fun insertStory(story: List<StoryEntity>)

    fun getStory() : Flow<List<StoryEntity>>

    suspend fun deleteAll()
}