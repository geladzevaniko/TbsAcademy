package com.example.projecttemplate.models


data class OrderItem(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val image: Int,
    val colorName: String,
    val color: Int,
    val quantity: Int,
    val price: Int,
    val status: OrderStatus
)