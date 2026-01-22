package com.example.composetemplate.data.remote.mapper.order

import com.example.composetemplate.data.remote.dto.order.OrderDto
import com.example.composetemplate.data.remote.dto.order.StatusEnum
import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus

fun OrderDto.toDomain() =
    Order(
        id = id,
        orderNumber = orderNumber,
        data = date,
        trackingNumber = trackingNumber,
        quantity = quantity,
        subtotal = subtotal,
        status = status.toDomain()
    )

fun StatusEnum.toDomain(): OrderStatus = when (this) {
    StatusEnum.PENDING -> OrderStatus.PENDING
    StatusEnum.DELIVERED -> OrderStatus.DELIVERED
    StatusEnum.CANCELED -> OrderStatus.CANCELED
}

fun List<OrderDto>.toDomain(): List<Order> {
    return this.map { it.toDomain() }
}