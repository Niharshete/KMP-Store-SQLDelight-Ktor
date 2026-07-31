package com.learn.learnsqldelightwithktor.di



import com.learn.learnsqldelightwithktor.presentation.store.StoreViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val viewModelModule = module {

    viewModel {

        StoreViewModel(

            getProductsUseCase = get(),

            refreshProductsUseCase = get()

        )

    }


}
