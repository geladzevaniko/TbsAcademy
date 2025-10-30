package com.example.homework14.models

import android.os.Parcelable
import com.example.homework14.OrderStatus
import kotlinx.parcelize.Parcelize

@Parcelize
data class OrderItem (
    val id: Int,
    val data: Long = System.currentTimeMillis(),
    val trackingNumber: Int,
    val quantity: Int,
    val subTotal: Int,
    val status: OrderStatus = OrderStatus.PENDING
) : Parcelable