package com.learn.learnsqldelightwithktor.domain.usecase

import com.learn.learnsqldelightwithktor.domain.repository.ProductRepository

class GetProductByIdUseCase(
    private val repository: ProductRepository
) {

    operator fun invoke(
        id: Int
    ) = repository.getProductById(id)

}