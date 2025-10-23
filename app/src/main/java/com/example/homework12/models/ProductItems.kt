package com.example.homework12.models

import androidx.annotation.DrawableRes

data class ProductItems(
    @DrawableRes val image: Int,
    val title : String,
    val price : Int,
    val category: String
)