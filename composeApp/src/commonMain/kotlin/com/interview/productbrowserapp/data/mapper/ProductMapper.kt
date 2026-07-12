package com.interview.productbrowserapp.data.mapper

import com.interview.productbrowserapp.data.model.ProductDto
import com.interview.productbrowserapp.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        discountPercentage = discountPercentage,
        rating = rating,
        stock = stock,
        brand = brand ?: "Unknown Brand",
        category = category,
        thumbnail = thumbnail,
        images = images
    )
}

