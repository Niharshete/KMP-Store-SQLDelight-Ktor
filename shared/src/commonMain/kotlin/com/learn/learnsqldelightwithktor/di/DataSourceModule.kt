package com.learn.learnsqldelightwithktor.di


import com.learn.learnsqldelightwithktor.data.local.datasource.ProductLocalDataSource
import com.learn.learnsqldelightwithktor.data.local.datasource.ProductLocalDataSourceImpl
import com.learn.learnsqldelightwithktor.data.remote.datasource.ProductRemoteDataSource
import com.learn.learnsqldelightwithktor.data.remote.datasource.ProductRemoteDataSourceImpl
import org.koin.dsl.module


val dataSourceModule = module {

    single<ProductLocalDataSource> {
        ProductLocalDataSourceImpl(
            database = get()
        )
    }


    single<ProductRemoteDataSource> {
        ProductRemoteDataSourceImpl(
            api = get()
        )

    }

}
