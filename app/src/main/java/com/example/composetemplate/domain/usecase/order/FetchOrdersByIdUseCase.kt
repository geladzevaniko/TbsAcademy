package com.example.composetemplate.domain.usecase.order

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.repository.order.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchOrdersByIdUseCase @Inject constructor(
    private val repository: OrderRepository
) {
    suspend operator fun invoke(orderId : Int) : Flow<Resource<Order>> {
        return repository.fetchOrderById(orderId)
    }
}