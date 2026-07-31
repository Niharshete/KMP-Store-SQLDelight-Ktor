package com.learn.learnsqldelightwithktor

import android.app.Application
import com.learn.learnsqldelightwithktor.di.androidDatabaseModule
import com.learn.learnsqldelightwithktor.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class StoreApp : Application() {

    override fun onCreate() {

        super.onCreate()

        startKoin {

            androidContext(this@StoreApp)

            modules(
                appModules +
                        androidDatabaseModule
            )

        }
    }
}
