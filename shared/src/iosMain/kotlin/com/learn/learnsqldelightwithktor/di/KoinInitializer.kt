package com.learn.learnsqldelightwithktor.di

import org.koin.core.context.startKoin

object KoinInitializer {

    fun start() {
        startKoin {
            modules(
                appModules + iosDatabaseModule
            )
        }
    }
}
