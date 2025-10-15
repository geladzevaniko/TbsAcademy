package com.example.quiz2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id : Int,
    val firstName: String,
    val lastName: String,
    val birthday: String,
    val address: String,
    val email: String
) : Parcelable