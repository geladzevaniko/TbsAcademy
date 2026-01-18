package com.example.homework33.domain.repository.category

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.category.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    suspend fun fetchCategory() : Flow<Resource<List<Category>>>
}