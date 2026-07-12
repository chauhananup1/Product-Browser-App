package com.interview.productbrowserapp.domain.usecase

import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(limit: Int = 30, skip: Int = 0): Result<List<Product>> {
        return repository.getProducts(limit, skip)
    }
}

