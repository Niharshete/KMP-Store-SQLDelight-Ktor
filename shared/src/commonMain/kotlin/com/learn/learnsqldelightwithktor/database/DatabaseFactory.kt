package com.learn.learnsqldelightwithktor.database

class DatabaseFactory(
    private val driverFactory: DriverFactory
) {

    fun createDatabase(): ProductDatabase {

        return ProductDatabase(
            driverFactory.createDriver()
        )
    }


}