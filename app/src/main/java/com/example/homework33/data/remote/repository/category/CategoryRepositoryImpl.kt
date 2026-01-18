package com.example.homework33.data.remote.repository.category

import com.example.homework33.data.remote.common.HandleResponse
import com.example.homework33.data.remote.common.asResource
import com.example.homework33.data.remote.mapper.category.toDomain
import com.example.homework33.data.remote.service.category.CategoryService
import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.category.Category
import com.example.homework33.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val service: CategoryService,
    private val handleResponse: HandleResponse
) : CategoryRepository{
    override suspend fun fetchCategory(): Flow<Resource<List<Category>>> {
        return handleResponse.safeApiCall {
            service.getCategory()
        }.asResource { dto ->
            dto.map { it.toDomain() }
        }
    }
}