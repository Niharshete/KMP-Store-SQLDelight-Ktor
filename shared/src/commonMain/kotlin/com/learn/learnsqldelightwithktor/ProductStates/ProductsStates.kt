package com.learn.learnsqldelightwithktor.ProductStates

import com.learn.learnsqldelightwithktor.domain.model.Product

sealed class ProductsStates {

    data object Loading : ProductsStates()

    data object Idle : ProductsStates()

    data class Success(val product: List<Product>) : ProductsStates()

    data class Error(val message: String) : ProductsStates()
}