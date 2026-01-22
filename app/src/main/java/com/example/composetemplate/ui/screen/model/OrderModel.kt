package com.example.composetemplate.ui.screen.model


data class OrderModel(
    val id: Int,
    val orderNumber: String,
    val data: String,
    val trackingNumber: String,
    val quantity : String,
    val subtotal : String,
    val status : OrderStatusEnum,
)