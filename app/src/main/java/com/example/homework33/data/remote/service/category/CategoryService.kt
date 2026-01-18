package com.example.homework33.data.remote.service.category

import com.example.homework33.data.remote.EndpointConst.CATEGORY_ENDPOINT
import com.example.homework33.data.remote.dto.category.CategoryDto
import retrofit2.Response
import retrofit2.http.GET

interface CategoryService {
    @GET(CATEGORY_ENDPOINT)
    suspend fun getCategory() : Response<List<CategoryDto>>
}