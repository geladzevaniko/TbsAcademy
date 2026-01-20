package com.example.homework33.domain.usecase.product

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.product.Product
import com.example.homework33.domain.repository.product.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FetchProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(category: String) : Flow<Resource<List<Product>>> {
        return repository.getProduct().map { resource ->
            when(resource){
                is Resource.Success -> {
                    val filteredList = if (category.equals("all")) {
                        resource.data
                    } else {
                        resource.data.filter { it.category == category }
                    }
                    Resource.Success(filteredList)
                }
                is Resource.Error -> Resource.Error(resource.errorMessage)
                is Resource.Loader -> Resource.Loader(resource.isLoading)
            }
        }
    }
}

