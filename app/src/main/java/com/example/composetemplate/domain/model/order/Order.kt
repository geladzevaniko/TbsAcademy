package com.example.composetemplate.domain.model.order



data class Order(
    val id: Int,
    val orderNumber: String,
    val data: String,
    val trackingNumber: String,
    val quantity: Int,
    val subtotal: Int,
    val status: OrderStatus,
)