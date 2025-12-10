package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.local.room.source.PostLocalDataSource
import com.example.projecttemplate.data.mapper.post.toDomain
import com.example.projecttemplate.data.mapper.post.toEntity
import com.example.projecttemplate.data.remote.source.PostRemoteDataSource
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetPost
import com.example.projecttemplate.domain.repository.PostRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.collections.map

class PostRepositoryImpl @Inject constructor(
    private val localDataSource: PostLocalDataSource,
    private val remoteDataSource: PostRemoteDataSource
) : PostRepository {

    override suspend fun getPost(): Flow<Resource<List<GetPost>>>  = flow {
        emit(Resource.Loader(true))

        try {
            val remote = remoteDataSource.getPosts()
            val entities = remote.map { it.toEntity() }
            localDataSource.insertPosts(entities)
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }

        emit(Resource.Loader(false))


        localDataSource.getPosts().map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }.collect { emit(it) }
    }
}
