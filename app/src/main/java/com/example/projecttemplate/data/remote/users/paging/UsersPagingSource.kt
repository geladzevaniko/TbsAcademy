package com.example.projecttemplate.data.remote.users.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import coil.network.HttpException
import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.data.remote.users.service.UsersService
import okio.IOException
import java.lang.Exception

class UsersPagingSource(
    private val api: UsersService
) : PagingSource<Int, UsersDto>() {

    override fun getRefreshKey(state: PagingState<Int, UsersDto>): Int? {
        return state.anchorPosition
    }


    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UsersDto> {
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
                LoadResult.Error(Exception("HTTP ${response.code()}"))
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
