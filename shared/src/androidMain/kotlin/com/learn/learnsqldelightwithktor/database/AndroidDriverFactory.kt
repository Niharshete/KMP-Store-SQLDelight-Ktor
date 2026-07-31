package com.learn.learnsqldelightwithktor.database

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

class AndroidDriverFactory(
    private val context: Context
) : DriverFactory {


    override fun createDriver(): SqlDriver {

        return AndroidSqliteDriver(
            schema = ProductDatabase.Schema,
            context = context,
            name = "product.db"
        )
    }
}