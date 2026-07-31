package com.learn.learnsqldelightwithktor.domain.usecase

import com.learn.learnsqldelightwithktor.domain.repository.ProductRepository

class RefreshProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke() {
        repository.refreshProducts()
    }

}

