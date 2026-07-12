package com.interview.productbrowserapp.domain.usecase

import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String): Result<List<Product>> {
        return repository.searchProducts(query)
    }
}

