package com.example.homework13.models

data class AddressItem(
    val id: Long,
    val title: String,
    val address: String,
    val isActive : Boolean = false
)