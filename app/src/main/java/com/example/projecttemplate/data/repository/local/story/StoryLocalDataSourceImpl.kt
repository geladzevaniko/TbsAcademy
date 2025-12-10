package com.example.projecttemplate.data.repository.local.story

import com.example.projecttemplate.data.local.room.source.StoryLocalDataSource
import com.example.projecttemplate.data.local.room.dao.StoryDao
import com.example.projecttemplate.data.local.room.entity.StoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StoryLocalDataSourceImpl @Inject constructor(
    private val dao: StoryDao
) : StoryLocalDataSource{
    override suspend fun insertStory(story: List<StoryEntity>) {
        dao.insertStory(story)
    }

    override fun getStory(): Flow<List<StoryEntity>> {
        return dao.getStory()
    }

    override suspend fun deleteAll() {
        dao.clearStories()
    }
}