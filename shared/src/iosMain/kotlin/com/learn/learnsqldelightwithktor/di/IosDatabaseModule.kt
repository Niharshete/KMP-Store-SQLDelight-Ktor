package com.learn.learnsqldelightwithktor.di

import app.cash.sqldelight.db.SqlDriver
import com.learn.learnsqldelightwithktor.database.DriverFactory
import com.learn.learnsqldelightwithktor.database.IOSDriverFactory
import org.koin.dsl.module

val iosDatabaseModule = module {

    single<DriverFactory> {
        IOSDriverFactory()
    }

    single<SqlDriver> {
        get<DriverFactory>().createDriver()
    }
}