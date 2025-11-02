package com.example.projecttemplate.view_model

import androidx.lifecycle.ViewModel
import com.example.projecttemplate.models.OrderItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.projecttemplate.R
import com.example.projecttemplate.models.OrderStatus

class OrdersViewModel : ViewModel() {

    private var _ordersList = MutableStateFlow<List<OrderItem>>(value = emptyList())
    val ordersList = _ordersList.asStateFlow()

    init {
        _ordersList.value = listOf<OrderItem>(
            OrderItem(
                title = "Lawson Chair",
                image =  R.mipmap.chair,
                colorName = "Blue Grey",
                color = R.color.dark_blue_5d788b,
                quantity = 5,
                price = 123,
                status = OrderStatus.ACTIVE
            ),
            OrderItem(
                title = "Parabolic Reflector",
                image =  R.mipmap.lamp,
                colorName = "Brown",
                color = R.color.brown,
                quantity = 3,
                price = 170,
                status = OrderStatus.ACTIVE
            ),
            OrderItem(
                title = "Mini Wooden Table",
                image =  R.mipmap.table,
                colorName = "Brown",
                color = R.color.brown,
                quantity = 5,
                price = 160,
                status = OrderStatus.ACTIVE
            ),
            OrderItem(
                title = "Wooden Wardrobe",
                image =  R.mipmap.wooden_wardrobe,
                colorName = "Brown",
                color = R.color.brown,
                quantity = 1,
                price = 385,
                status = OrderStatus.ACTIVE
            ),
            OrderItem(
                title = "Modern Wingback",
                image =  R.mipmap.comfort_chair,
                colorName = "Black",
                color = R.color.black,
                quantity = 1,
                price = 280,
                status = OrderStatus.COMPLETED
            ),
            OrderItem(
                title = "Wooden Chair",
                image =  R.mipmap.wood_chair,
                colorName = "Brown",
                color = R.color.brown,
                quantity = 7,
                price = 60,
                status = OrderStatus.COMPLETED
            ),
            OrderItem(
                title = "Mirrored Reflector",
                image =  R.mipmap.lamp_black,
                colorName = "Black",
                color = R.color.black,
                quantity = 1,
                price = 280,
                status = OrderStatus.COMPLETED
            ),
            OrderItem(
                title = "Mini Bookshelf",
                image =  R.mipmap.mini_bookshelf,
                colorName = "Brown",
                color = R.color.brown,
                quantity = 1,
                price = 280,
                status = OrderStatus.COMPLETED
            ),
        )
    }
}