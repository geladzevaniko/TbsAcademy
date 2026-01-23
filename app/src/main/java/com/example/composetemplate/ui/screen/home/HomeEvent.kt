package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.ui.screen.common.model.OrderModel
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum

sealed class HomeEvent {
    data class FilterOrders(
        val orderList: List<OrderModel>,
        val orderStatus: OrderStatusEnum
    ) : HomeEvent()

    data class StatusSelect(val selectedStatus: OrderStatusEnum) : HomeEvent()

    data object FetchOrders : HomeEvent()

}