package com.example.projecttemplate.data.repostory

import com.example.projecttemplate.data.local.UsersLocalDataSource
import com.example.projecttemplate.data.local.dao.UsersDao
import com.example.projecttemplate.data.local.entity.UsersEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UsersLocalDataSourceImpl  @Inject constructor(
    private val dao: UsersDao
) : UsersLocalDataSource{
    override suspend fun insertUsers(users: List<UsersEntity>) {
        dao.insertUsers(users)
    }

    override fun getUsers(): Flow<List<UsersEntity>> {
        return dao.getUsers()
    }

    override suspend fun deleteAll() {
        dao.deleteAll()
    }
}