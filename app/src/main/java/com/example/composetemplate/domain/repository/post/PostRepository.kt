package com.example.composetemplate.domain.repository.post

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.post.Post
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    suspend fun fetchPost(): Flow<Resource<List<Post>>>
}