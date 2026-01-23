package com.example.composetemplate.ui.screen.home.mapper.order

import com.example.composetemplate.domain.model.order.Order
import com.example.composetemplate.domain.model.order.OrderStatus
import com.example.composetemplate.ui.screen.common.model.OrderModel
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum

fun Order.toPresentation() =
    OrderModel(
        id = id,
        orderNumber = "#".plus(orderNumber),
        data = data,
        trackingNumber = trackingNumber,
        quantity = quantity.toString(),
        subtotal = "$".plus(subtotal),
        status = status.toPresentation()
    )

fun OrderStatus.toPresentation(): OrderStatusEnum = when (this) {
    OrderStatus.PENDING -> OrderStatusEnum.PENDING
    OrderStatus.DELIVERED -> OrderStatusEnum.DELIVERED
    OrderStatus.CANCELED -> OrderStatusEnum.CANCELED
}

fun List<Order>.toPresentation(): List<OrderModel> {
    return this.map { it.toPresentation() }
}