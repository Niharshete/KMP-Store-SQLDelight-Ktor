package com.learn.learnsqldelightwithktor.di

import com.learn.learnsqldelightwithktor.database.DriverFactory
import com.learn.learnsqldelightwithktor.database.ProductDatabase
import org.koin.dsl.module


val databaseModule = module {

    single {
        ProductDatabase(
            driver = get<DriverFactory>().createDriver()
        )
    }

    single<ProductDatabase> {
        ProductDatabase(
            driver = get()
        )
    }
}
