package com.example.homework33.domain.usecase.product

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.category.Category
import com.example.homework33.domain.model.product.Product
import com.example.homework33.domain.repository.category.CategoryRepository
import com.example.homework33.domain.repository.product.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke() : Flow<Resource<List<Product>>> {
        return repository.getProduct()
    }
}