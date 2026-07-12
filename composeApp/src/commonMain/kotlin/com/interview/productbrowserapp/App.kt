package com.interview.productbrowserapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.interview.productbrowserapp.data.api.DummyJsonApi
import com.interview.productbrowserapp.data.repository.ProductRepositoryImpl
import com.interview.productbrowserapp.domain.usecase.GetProductByIdUseCase
import com.interview.productbrowserapp.domain.usecase.GetProductsUseCase
import com.interview.productbrowserapp.domain.usecase.GetProductsByCategoryUseCase
import com.interview.productbrowserapp.domain.usecase.SearchProductsUseCase
import com.interview.productbrowserapp.presentation.ui.screen.ProductDetailScreen
import com.interview.productbrowserapp.presentation.ui.screen.ProductListScreen
import com.interview.productbrowserapp.presentation.viewmodel.ProductDetailViewModel
import com.interview.productbrowserapp.presentation.viewmodel.ProductListViewModel

sealed class Screen {
    object ProductList : Screen()
    data class ProductDetail(val productId: Int) : Screen()
}

@Composable
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            var currentScreen by remember { mutableStateOf<Screen>(Screen.ProductList) }
            
            // Initialize dependencies
            val api = remember { DummyJsonApi() }
            val repository = remember(api) { ProductRepositoryImpl(api) }
            val getProductsUseCase = remember(repository) { GetProductsUseCase(repository) }
            val searchProductsUseCase = remember(repository) { SearchProductsUseCase(repository) }
            val getProductsByCategoryUseCase = remember(repository) { GetProductsByCategoryUseCase(repository) }
            val getProductByIdUseCase = remember(repository) { GetProductByIdUseCase(repository) }
            
            // Navigation
            when (val screen = currentScreen) {
                is Screen.ProductList -> {
                    val viewModel = remember {
                        ProductListViewModel(getProductsUseCase, searchProductsUseCase, getProductsByCategoryUseCase)
                    }
                    ProductListScreen(
                        viewModel = viewModel,
                        onProductClick = { product ->
                            currentScreen = Screen.ProductDetail(product.id)
                        }
                    )
                }
                is Screen.ProductDetail -> {
                    val viewModel = remember(screen.productId) {
                        ProductDetailViewModel(getProductByIdUseCase, screen.productId)
                    }
                    ProductDetailScreen(
                        viewModel = viewModel,
                        onBackClick = {
                            currentScreen = Screen.ProductList
                        }
                    )
                }
            }
        }
    }
}
