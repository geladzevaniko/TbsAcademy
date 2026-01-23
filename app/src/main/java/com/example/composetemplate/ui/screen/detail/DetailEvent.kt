package com.example.composetemplate.ui.screen.detail

import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum

sealed class DetailEvent {
    data class FetchOrderById(val orderId : Int) : DetailEvent()
    data class SelectStatus(val status : OrderStatusEnum) : DetailEvent()
    data class UpdateOrderStatus(val orderId: Int, val status : OrderStatusEnum) : DetailEvent()
}