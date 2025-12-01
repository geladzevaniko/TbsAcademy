package com.example.projecttemplate.presentation.screen.register

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RegisterModel (
    val email: String,
    val password: String,
    val repeatPassword : String
) : Parcelable