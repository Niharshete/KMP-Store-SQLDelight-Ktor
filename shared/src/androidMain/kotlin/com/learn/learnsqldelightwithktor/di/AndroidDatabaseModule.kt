package com.learn.learnsqldelightwithktor.di

import app.cash.sqldelight.db.SqlDriver
import com.learn.learnsqldelightwithktor.database.AndroidDriverFactory
import com.learn.learnsqldelightwithktor.database.DriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidDatabaseModule = module {

    single<DriverFactory> {
        AndroidDriverFactory(
            context = androidContext()
        )
    }

    single<SqlDriver> {
        get<DriverFactory>().createDriver()
    }
}