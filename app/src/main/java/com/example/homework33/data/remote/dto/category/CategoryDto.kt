package com.example.homework33.data.remote.dto.category

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto (
    val id : Int,
    val category: String,
)