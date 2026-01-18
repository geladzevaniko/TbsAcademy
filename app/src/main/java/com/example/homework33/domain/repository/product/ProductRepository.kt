package com.example.homework33.domain.repository.product

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.product.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProduct() : Flow<Resource<List<Product>>>
}