package com.interview.productbrowserapp.data.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import com.interview.productbrowserapp.data.model.ProductsResponseDto

class DummyJsonApi {
    
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }
    
    private val baseUrl = "https://dummyjson.com"
    
    suspend fun getProducts(limit: Int = 30, skip: Int = 0): ProductsResponseDto {
        return client.get("$baseUrl/products") {
            parameter("limit", limit)
            parameter("skip", skip)
        }.body()
    }
    
    suspend fun searchProducts(query: String): ProductsResponseDto {
        return client.get("$baseUrl/products/search") {
            parameter("q", query)
        }.body()
    }
    
    suspend fun getProductsByCategory(category: String): ProductsResponseDto {
        return client.get("$baseUrl/products/category/$category").body()
    }
    
    suspend fun getProductById(id: Int): com.interview.productbrowserapp.data.model.ProductDto {
        return client.get("$baseUrl/products/$id").body()
    }
    
    fun close() {
        client.close()
    }
}

