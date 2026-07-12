package com.interview.productbrowserapp.data.repository

import com.interview.productbrowserapp.data.api.DummyJsonApi
import com.interview.productbrowserapp.data.mapper.toDomain
import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: DummyJsonApi
) : ProductRepository {
    
    override suspend fun getProducts(limit: Int, skip: Int): Result<List<Product>> {
        return try {
            val response = api.getProducts(limit, skip)
            Result.success(response.products.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun searchProducts(query: String): Result<List<Product>> {
        return try {
            val response = api.searchProducts(query)
            Result.success(response.products.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getProductsByCategory(category: String): Result<List<Product>> {
        return try {
            val response = api.getProductsByCategory(category)
            Result.success(response.products.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getProductById(id: Int): Result<Product> {
        return try {
            val product = api.getProductById(id)
            Result.success(product.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
