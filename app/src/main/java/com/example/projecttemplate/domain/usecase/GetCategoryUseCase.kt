package com.example.projecttemplate.domain.usecase

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.Category
import com.example.projecttemplate.domain.repository.CategoryRepository
import com.example.projecttemplate.domain.util.filterRecursive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {

    suspend operator fun invoke(query: String): Flow<Resource<List<Category>>> {
        return repository.getCategory().map { resource ->
            when (resource) {
                is Resource.Success -> {
                    val filtered = if (query.isBlank()) {
                        resource.data
                    } else {
                        resource.data.filterRecursive(query)
                    }
                    Resource.Success(filtered)
                }
                is Resource.Error -> resource
                is Resource.Loader -> resource
            }
        }
    }

}
