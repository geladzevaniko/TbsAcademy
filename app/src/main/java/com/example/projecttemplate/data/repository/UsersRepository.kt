package com.example.projecttemplate.data.repository
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.data.remote.users.paging.UsersPagingSource
import com.example.projecttemplate.data.remote.users.service.UsersService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UsersRepository @Inject constructor(private val api: UsersService){

    fun getUsers(): Flow<PagingData<UsersDto>>{
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { UsersPagingSource(api)}
        ).flow
    }
}