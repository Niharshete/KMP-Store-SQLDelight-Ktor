package com.learn.learnsqldelightwithktor.di

import com.learn.learnsqldelightwithktor.domain.usecase.GetProductByIdUseCase
import com.learn.learnsqldelightwithktor.domain.usecase.GetProductsUseCase
import com.learn.learnsqldelightwithktor.domain.usecase.RefreshProductsUseCase
import org.koin.dsl.module


val useCaseModule = module {
    factory {
        GetProductsUseCase(
            repository = get()
        )
    }

    factory {
        GetProductByIdUseCase(
            repository = get()
        )

    }

    factory {
        RefreshProductsUseCase(
            repository = get()

        )

    }

}
