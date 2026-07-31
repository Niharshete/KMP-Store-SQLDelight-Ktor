package com.learn.learnsqldelightwithktor.di

import com.learn.learnsqldelightwithktor.domain.repository.ProductRepository
import com.learn.learnsqldelightwithktor.domain.repository.ProductRepositoryImpl
import org.koin.dsl.module


val repositoryModule = module {

    single<ProductRepository> {


        ProductRepositoryImpl(

            localDataSource = get(),

            remoteDataSource = get()

        )

    }

}
