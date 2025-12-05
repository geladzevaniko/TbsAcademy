package com.example.projecttemplate.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projecttemplate.data.local.entity.UsersEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UsersDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UsersEntity>)

    @Query("SELECT * FROM users")
    fun getUsers(): Flow<List<UsersEntity>>

    @Query("DELETE FROM users")
    suspend fun deleteAll()
}