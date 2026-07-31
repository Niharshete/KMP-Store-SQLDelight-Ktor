package com.learn.learnsqldelightwithktor.domain.usecase

import com.learn.learnsqldelightwithktor.domain.filter.ProductFilter
import com.learn.learnsqldelightwithktor.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {

    operator fun invoke(
        filter: ProductFilter
    ) =
        repository.getProducts(filter)
}