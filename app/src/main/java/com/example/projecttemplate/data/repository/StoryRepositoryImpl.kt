package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.common.exceptionToMessage
import com.example.projecttemplate.data.local.room.source.StoryLocalDataSource
import com.example.projecttemplate.data.mapper.story.toDomain
import com.example.projecttemplate.data.mapper.story.toEntity
import com.example.projecttemplate.data.remote.source.StoryRemoteDataSource
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetStory
import com.example.projecttemplate.domain.repository.StoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StoryRepositoryImpl @Inject constructor(
    private val localDataSource: StoryLocalDataSource,
    private val remoteDataSource: StoryRemoteDataSource
) : StoryRepository {

    override suspend fun getStory(): Flow<Resource<List<GetStory>>> = flow {
        emit(Resource.Loader(true))

        try {
            val remoteStory = remoteDataSource.getStory()
            val storyEntity = remoteStory.map { it.toEntity() }
            localDataSource.insertStory(storyEntity)
        } catch (e: Exception) {
            emit(Resource.Error(exceptionToMessage(e)))
        }

        emit(Resource.Loader(false))

        localDataSource.getStory().map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }.collect { emit(it) }
    }

}