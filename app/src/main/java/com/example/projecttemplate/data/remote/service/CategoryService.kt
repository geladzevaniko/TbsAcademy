package com.example.projecttemplate.data.remote.service

import com.example.projecttemplate.data.remote.NetworkConstants.CATEGORY_ENDPOINT
import com.example.projecttemplate.data.remote.dto.CategoryDto
import retrofit2.Response
import retrofit2.http.GET

interface CategoryService{
    @GET(CATEGORY_ENDPOINT)
    suspend fun getCategory() : Response<List<CategoryDto>>
}