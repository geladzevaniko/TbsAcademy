package com.example.projecttemplate.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class CardItem (
    val id: Long = System.currentTimeMillis(),
    val type: String,
    val holderName: String,
    val cardNumber: String,
    val expiry: String,
    val cvv: String,
    val image: String,
) : Parcelable