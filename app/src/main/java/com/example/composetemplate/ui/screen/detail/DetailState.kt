package com.example.composetemplate.ui.screen.detail

import com.example.composetemplate.ui.screen.common.model.OrderModel
import com.example.composetemplate.ui.screen.common.model.OrderStatusEnum

data class DetailState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val order: OrderModel? = null,
    val orderStatusList: List<OrderStatusEnum> = OrderStatusEnum.entries,
    val selectedStatus: OrderStatusEnum = OrderStatusEnum.PENDING,
)