package com.example.homework14.view_model

import androidx.lifecycle.ViewModel
import com.example.homework14.OrderStatus
import com.example.homework14.models.OrderItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedViewModel : ViewModel() {

    val statusButtons = mutableListOf(
        OrderStatus.PENDING,
        OrderStatus.DELIVERED,
        OrderStatus.CANCELED
    )

    private val _ordersList = MutableStateFlow<List<OrderItem>>(emptyList())
    val ordersList = _ordersList.asStateFlow()

    private val _selectedStatus = MutableStateFlow(OrderStatus.PENDING)
    val selectedStatus = _selectedStatus.asStateFlow()

    init {
        _ordersList.value = listOf<OrderItem>(
            OrderItem(1589, trackingNumber = 19235252, quantity = 15, subTotal = 560),
            OrderItem(1785, trackingNumber = 12235278, quantity = 17, subTotal = 780, status = OrderStatus.CANCELED),
            OrderItem(1689, trackingNumber = 11235274, quantity = 3, subTotal = 110),
            OrderItem(1432, trackingNumber = 19235265, quantity = 20, subTotal = 855, status = OrderStatus.DELIVERED),
            OrderItem(1558, trackingNumber = 47235285, quantity = 7, subTotal = 125),
        )
    }

    fun statusFilter(status: OrderStatus){
        _selectedStatus.value = status
    }

}