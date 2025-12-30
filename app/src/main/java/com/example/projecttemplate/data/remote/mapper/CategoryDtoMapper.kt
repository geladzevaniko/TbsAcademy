package com.example.projecttemplate.data.remote.mapper

import com.example.projecttemplate.data.remote.dto.CategoryDto
import com.example.projecttemplate.domain.model.Category


fun CategoryDto.toDomain(): Category {
    return Category(
        id = id,
        name = name,
        children = children.map { it.toDomain() }
    )
}
