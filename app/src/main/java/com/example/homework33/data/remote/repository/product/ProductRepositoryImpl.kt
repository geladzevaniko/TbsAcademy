package com.example.homework33.data.remote.repository.product

import com.example.homework33.data.remote.common.HandleResponse
import com.example.homework33.data.remote.common.asResource
import com.example.homework33.data.remote.mapper.product.toDomain
import com.example.homework33.data.remote.service.product.ProductService
import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.product.Product
import com.example.homework33.domain.repository.product.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val service: ProductService,
    private val handleResponse: HandleResponse
) : ProductRepository {
    override suspend fun getProduct(): Flow<Resource<List<Product>>> {
        return handleResponse.safeApiCall {
            service.getProduct()
        }.asResource { dto ->
            dto.map { it.toDomain() }
        }
    }
}