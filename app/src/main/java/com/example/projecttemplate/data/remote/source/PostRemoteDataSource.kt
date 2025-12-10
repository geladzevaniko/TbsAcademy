package com.example.projecttemplate.data.remote.source

import com.example.projecttemplate.data.remote.model.post.PostDto

interface PostRemoteDataSource {
    suspend fun getPosts(): List<PostDto>
}