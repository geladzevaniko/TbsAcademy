package com.example.composetemplate.ui.screen

import com.example.composetemplate.ui.screen.model.OrderModel
import com.example.composetemplate.ui.screen.model.OrderStatusEnum

sealed class HomeEvent {
    data class FilterOrders(
        val orderList: List<OrderModel>,
        val orderStatus: OrderStatusEnum
    ) : HomeEvent()

    data class StatusSelect(val selectedStatus: OrderStatusEnum) : HomeEvent()

}