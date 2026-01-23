package com.example.composetemplate.ui.screen.common.model


data class OrderModel(
    val id: Int,
    val orderNumber: String,
    val data: String,
    val trackingNumber: String,
    val quantity : String,
    val subtotal : String,
    val status : OrderStatusEnum,
)