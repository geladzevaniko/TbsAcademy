package com.example.composetemplate.domain.repository.order

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    suspend fun fetchOrder() : Flow<Resource<List<Order>>>
    suspend fun fetchOrderById(orderId: Int) : Flow<Resource<Order>>

    suspend fun updateOrderStatus(orderId: Int, status: OrderStatus): Flow<Resource<Order>>
}