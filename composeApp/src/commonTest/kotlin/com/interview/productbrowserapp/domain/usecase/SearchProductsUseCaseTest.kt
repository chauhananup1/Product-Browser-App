package com.interview.productbrowserapp.domain.usecase

import com.interview.productbrowserapp.domain.model.Product
import com.interview.productbrowserapp.domain.repository.ProductRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SearchProductsUseCaseTest {
    
    @Test
    fun `test SearchProductsUseCase returns success result with matching products`() {
        // Arrange
        val expectedProducts = listOf(
            Product(
                id = 1,
                title = "iPhone",
                description = "Test Description",
                price = 999.99,
                discountPercentage = 0.0,
                rating = 4.8,
                stock = 50,
                brand = "Apple",
                category = "smartphone",
                thumbnail = "https://example.com/image.jpg",
                images = listOf()
            )
        )
        
        val mockRepository = object : ProductRepository {
            override suspend fun getProducts(limit: Int, skip: Int) = Result.success(emptyList())
            override suspend fun searchProducts(query: String) = Result.success(expectedProducts)
            override suspend fun getProductsByCategory(category: String) = Result.success(emptyList())
            override suspend fun getProductById(id: Int) = Result.success(expectedProducts.first())
        }
        
        val useCase = SearchProductsUseCase(mockRepository)
        
        // Act
        val result = useCase("iPhone")
        
        // Assert
        assertTrue(result.isSuccess)
        assertEquals(expectedProducts, result.getOrNull())
    }
}

