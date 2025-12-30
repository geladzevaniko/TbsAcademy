package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    suspend fun getCategory() : Flow<Resource<List<Category>>>
}