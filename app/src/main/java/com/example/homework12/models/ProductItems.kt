package com.example.homework12.models

import androidx.annotation.DrawableRes

data class ProductItems(
    val id: Long,
    @DrawableRes val image: Int,
    val title: String,
    val price: Int,
    val category: String
)