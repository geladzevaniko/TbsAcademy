package com.example.homework13.models

import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class AddressItem(
    val id: Long,
    val title: String,
    val address: String,
    var isSelected : Boolean = false
) : Parcelable