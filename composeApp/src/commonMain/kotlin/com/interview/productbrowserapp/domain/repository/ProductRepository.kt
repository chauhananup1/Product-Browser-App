package com.interview.productbrowserapp.domain.repository

import com.interview.productbrowserapp.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(limit: Int = 30, skip: Int = 0): Result<List<Product>>
    suspend fun searchProducts(query: String): Result<List<Product>>
    suspend fun getProductsByCategory(category: String): Result<List<Product>>
    suspend fun getProductById(id: Int): Result<Product>
}

