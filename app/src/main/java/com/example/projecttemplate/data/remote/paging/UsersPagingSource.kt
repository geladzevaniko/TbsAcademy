package com.example.projecttemplate.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.projecttemplate.data.remote.models.users.UsersDto
import com.example.projecttemplate.data.remote.service.users.UsersService
import retrofit2.HttpException
import java.lang.Exception

class UsersPagingSource(
    private val api: UsersService
) : PagingSource<Int, UsersDto.UsersModelDto>() {

    override fun getRefreshKey(state: PagingState<Int, UsersDto.UsersModelDto>): Int? {
        return state.anchorPosition
    }


    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UsersDto.UsersModelDto> {
        return try {
            val page = params.key ?: 1
            val response = api.getUsers(page)

            if (response.isSuccessful) {
                val body = response.body()!!

                LoadResult.Page(
                    data = body.data,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page >= body.totalPages) null else page + 1
                )
            } else {
                LoadResult.Error(HttpException(response))
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
