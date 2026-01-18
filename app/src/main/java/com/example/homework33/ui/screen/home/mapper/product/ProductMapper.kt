package com.example.homework33.ui.screen.home.mapper.product

import com.example.homework33.domain.model.product.Product
import com.example.homework33.ui.screen.home.model.product.ProductModel

fun Product.toPresentation() =
    ProductModel(
        id = id,
        title = title,
        price = price,
        image = image,
        category = category
    )

fun List<Product>.toPresentation(): List<ProductModel> = this.map { it.toPresentation() }
