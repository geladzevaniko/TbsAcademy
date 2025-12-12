package com.example.projecttemplate.data.local.model.session

data class Session(
    val accessToken: String,
    val refreshToken: String,
    val expiresAt: Long
)