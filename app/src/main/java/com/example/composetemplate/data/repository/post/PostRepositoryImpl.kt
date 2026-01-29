package com.example.composetemplate.data.repository.post

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.mapper.post.toDomain
import com.example.composetemplate.data.remote.service.post.PostService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.post.Post
import com.example.composetemplate.domain.repository.post.PostRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val service: PostService,
    private val handleResponse: HandleResponse
): PostRepository{

    override suspend fun fetchPost(): Flow<Resource<List<Post>>> {
        return handleResponse.safeApiCall {
            service.fetchPost()
        }.asResource { it.toDomain() }
    }
}