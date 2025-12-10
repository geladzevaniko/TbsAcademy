package com.example.projecttemplate.data.repository.local.post

import com.example.projecttemplate.data.local.room.dao.PostDao
import com.example.projecttemplate.data.local.room.entity.PostEntity
import com.example.projecttemplate.data.local.room.source.PostLocalDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PostLocalDataSourceImpl @Inject constructor(
    private val dao: PostDao
) : PostLocalDataSource {

    override suspend fun insertPosts(posts: List<PostEntity>) {
        dao.insertPost(posts)
    }

    override fun getPosts(): Flow<List<PostEntity>> {
        return dao.getPost()
    }

    override suspend fun clearPosts() {
        dao.clearPost()
    }
}
