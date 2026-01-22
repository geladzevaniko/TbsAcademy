package com.example.composetemplate.domain.repository.order

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    suspend fun fetchOrder() : Flow<Resource<List<Order>>>
}