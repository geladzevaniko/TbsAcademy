package com.example.homework33.data.remote.mapper.category

import com.example.homework33.data.remote.dto.category.CategoryDto
import com.example.homework33.domain.model.category.Category

fun CategoryDto.toDomain() =
    Category(
        id = id,
        category = category
    )