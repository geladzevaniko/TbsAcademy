package com.example.homework33.data.remote.service.product

import com.example.homework33.data.remote.EndpointConst.PRODUCT_ENDPOINT
import com.example.homework33.data.remote.dto.product.ProductDto
import retrofit2.Response
import retrofit2.http.GET

interface ProductService {
    @GET(PRODUCT_ENDPOINT)
    suspend fun getProduct() : Response<List<ProductDto>>
}