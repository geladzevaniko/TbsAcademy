package com.example.projecttemplate.data.remote.auth.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class AuthDto(
    val email: String,
    val password: String,
) : Parcelable