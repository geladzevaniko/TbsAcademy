package com.example.composetemplate.data.repository

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.dto.order.StatusUpdateDto
import com.example.composetemplate.data.remote.mapper.order.toDomain
import com.example.composetemplate.data.remote.service.order.OrderService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus
import com.example.composetemplate.domain.repository.order.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val service: OrderService,
    private val handleResponse: HandleResponse
) : OrderRepository{
    override suspend fun fetchOrder(): Flow<Resource<List<Order>>> {
        return handleResponse.safeApiCall {
            service.fetchOrder()
        }.asResource { it.toDomain() }
    }

    override suspend fun fetchOrderById(orderId: Int): Flow<Resource<Order>> {
        return handleResponse.safeApiCall {
            service.fetchOrderById(orderId)
        }.asResource { it.toDomain() }
    }


    override suspend fun updateOrderStatus(orderId: Int, status: OrderStatus): Flow<Resource<Order>> {
        return handleResponse.safeApiCall {
            service.updateOrderStatus(orderId, StatusUpdateDto(status.name))
        }.asResource { it.toDomain() }
    }

}