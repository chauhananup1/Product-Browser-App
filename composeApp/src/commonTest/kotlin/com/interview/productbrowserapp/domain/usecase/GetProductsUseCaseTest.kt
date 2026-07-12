package com.interview.productbrowserapp.domain.usecase

import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GetProductsUseCaseTest {
    
    @Test
    fun `test GetProductsUseCase returns success result with products`() {
        // Arrange
        val expectedProducts = listOf(
            Product(
                id = 1,
                title = "Test Product",
                description = "Test Description",
                price = 99.99,
                discountPercentage = 0.0,
                rating = 4.5,
                stock = 100,
                brand = "Test Brand",
                category = "test",
                thumbnail = "https://example.com/image.jpg",
                images = listOf()
            )
        )
        
        val mockRepository = object : ProductRepository {
            override suspend fun getProducts(limit: Int, skip: Int) = Result.success(expectedProducts)
            override suspend fun searchProducts(query: String) = Result.success(emptyList())
            override suspend fun getProductsByCategory(category: String) = Result.success(emptyList())
            override suspend fun getProductById(id: Int) = Result.success(expectedProducts.first())
        }
        
        val useCase = GetProductsUseCase(mockRepository)
        
        // Act
        val result = useCase(limit = 10, skip = 0)
        
        // Assert
        assertTrue(result.isSuccess)
        assertEquals(expectedProducts, result.getOrNull())
    }
    
    @Test
    fun `test GetProductsUseCase returns failure result on error`() {
        // Arrange
        val mockRepository = object : ProductRepository {
            override suspend fun getProducts(limit: Int, skip: Int) = Result.failure(Exception("Network error"))
            override suspend fun searchProducts(query: String) = Result.success(emptyList())
            override suspend fun getProductsByCategory(category: String) = Result.success(emptyList())
            override suspend fun getProductById(id: Int) = Result.failure(Exception())
        }
        
        val useCase = GetProductsUseCase(mockRepository)
        
        // Act
        val result = useCase()
        
        // Assert
        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }
}

