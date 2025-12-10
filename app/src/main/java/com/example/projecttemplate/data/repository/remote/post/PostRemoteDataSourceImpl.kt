package com.example.projecttemplate.data.repository.remote.post

import com.example.projecttemplate.data.remote.model.post.PostDto
import com.example.projecttemplate.data.remote.service.post.PostService
import com.example.projecttemplate.data.remote.source.PostRemoteDataSource
import javax.inject.Inject

class PostRemoteDataSourceImpl @Inject constructor(
    private val service: PostService
) : PostRemoteDataSource {
    override suspend fun getPosts(): List<PostDto> {
        val response = service.getPost()
        return if (response.isSuccessful) {
            response.body() ?: emptyList()
        } else {
            throw Exception("${response.code()}")
        }
    }
}
