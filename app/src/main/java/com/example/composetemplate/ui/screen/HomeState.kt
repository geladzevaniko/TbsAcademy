package com.example.composetemplate.ui.screen

import com.example.composetemplate.ui.screen.model.OrderModel
import com.example.composetemplate.ui.screen.model.OrderStatusEnum

data class HomeState (
    val isLoading: Boolean = false,
    val error: String? = null,
    val orderList: List<OrderModel> = emptyList(),
    val filteredOrderList: List<OrderModel> = emptyList(),
    val orderStatusList: List<OrderStatusEnum> = OrderStatusEnum.entries,
    val selectedStatus: OrderStatusEnum = OrderStatusEnum.PENDING
)