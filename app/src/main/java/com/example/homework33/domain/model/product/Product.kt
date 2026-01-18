package com.example.homework33.domain.model.product

data class Product (
    val id: Int,
    val title: String,
    val price: String,
    val image: String?,
    val category: String
)