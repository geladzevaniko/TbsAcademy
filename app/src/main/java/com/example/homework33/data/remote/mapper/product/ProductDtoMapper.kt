package com.example.homework33.data.remote.mapper.product

import com.example.homework33.data.remote.dto.product.ProductDto
import com.example.homework33.domain.model.product.Product


fun ProductDto.toDomain() =
    Product(
        id = id,
        title = title,
        price = price,
        image = image,
        category = category
    )