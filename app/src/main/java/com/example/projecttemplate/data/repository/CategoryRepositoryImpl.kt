package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.remote.common.HandleResponse
import com.example.projecttemplate.data.remote.common.asResource
import com.example.projecttemplate.data.remote.mapper.toDomain
import com.example.projecttemplate.data.remote.service.CategoryService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.Category
import com.example.projecttemplate.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val service: CategoryService,
    private val handleResponse: HandleResponse
) : CategoryRepository{

    override suspend fun getCategory(): Flow<Resource<List<Category>>> {
        return handleResponse.safeApiCall {
            service.getCategory()
        }.asResource { dto ->
            dto.map { it.toDomain() }
        }
    }
}