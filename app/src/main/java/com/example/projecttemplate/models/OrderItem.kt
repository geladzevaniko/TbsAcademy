package com.example.projecttemplate.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class OrderItem(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val image: Int,
    val colorName: String,
    val color: Int,
    val quantity: Int,
    val price: Int,
    val status: OrderStatus
) : Parcelable