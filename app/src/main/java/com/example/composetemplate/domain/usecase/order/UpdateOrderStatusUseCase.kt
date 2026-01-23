package com.example.composetemplate.domain.usecase.order

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus
import com.example.composetemplate.domain.repository.order.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateOrderStatusUseCase @Inject constructor(
    private val repository: OrderRepository
) {
    suspend operator fun invoke(orderId: Int, status: OrderStatus): Flow<Resource<Order>> {
        return repository.updateOrderStatus(orderId, status)
    }
}
