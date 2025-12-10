package com.example.projecttemplate.data.local.room.source

import com.example.projecttemplate.data.local.room.entity.PostEntity
import kotlinx.coroutines.flow.Flow

interface PostLocalDataSource {
    suspend fun insertPosts(posts: List<PostEntity>)
    fun getPosts(): Flow<List<PostEntity>>
    suspend fun clearPosts()
}
