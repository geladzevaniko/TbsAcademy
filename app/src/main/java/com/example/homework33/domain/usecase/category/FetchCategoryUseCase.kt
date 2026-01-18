package com.example.homework33.domain.usecase.category

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.category.Category
import com.example.homework33.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke() : Flow<Resource<List<Category>>>{
        return repository.fetchCategory()
    }
}