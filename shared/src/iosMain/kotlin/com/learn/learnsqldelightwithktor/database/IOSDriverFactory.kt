package com.learn.learnsqldelightwithktor.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

class IOSDriverFactory : DriverFactory {


    override fun createDriver(): SqlDriver {

        return NativeSqliteDriver(
            schema = ProductDatabase.Schema,
            name = "product.db"
        )
    }
}