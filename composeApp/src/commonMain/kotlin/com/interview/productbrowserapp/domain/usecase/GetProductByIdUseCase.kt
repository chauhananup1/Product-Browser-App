package com.interview.productbrowserapp.domain.usecase

import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository

class GetProductByIdUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Result<Product> {
        return repository.getProductById(id)
    }
}

