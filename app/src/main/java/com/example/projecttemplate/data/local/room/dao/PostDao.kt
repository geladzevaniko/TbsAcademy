package com.example.projecttemplate.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projecttemplate.data.local.room.entity.PostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: List<PostEntity>)

    @Query("SELECT * FROM post")
    fun getPost(): Flow<List<PostEntity>>

    @Query("DELETE FROM post")
    suspend fun clearPost()
}
