package com.example.composetemplate.ui.screen.detail.mapper

import com.example.composetemplate.domain.model.order.OrderStatus
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum

fun OrderStatusEnum.toDomain(): OrderStatus {
    return when(this) {
        OrderStatusEnum.PENDING -> OrderStatus.PENDING
        OrderStatusEnum.DELIVERED -> OrderStatus.DELIVERED
        OrderStatusEnum.CANCELED -> OrderStatus.CANCELED
    }
}