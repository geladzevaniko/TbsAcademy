package com.example.projecttemplate.screen.models

import androidx.navigation.NavType


data class CardItem (
    val id: Int,
    val type: String,
    val holderName: String,
    val cardNumber: String,
    val expiry: String,
    val cvv: String,
    val image: String,
)