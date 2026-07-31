package com.learn.learnsqldelightwithktor.di

import com.learn.learnsqldelightwithktor.data.remote.api.ProductApi
import com.learn.learnsqldelightwithktor.data.remote.api.ProductApiImpl
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module


val networkModule = module {


    single {

        HttpClient {

            install(ContentNegotiation) {

                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        prettyPrint = true
                    }
                )

            }

            install(Logging) {
                level = LogLevel.ALL
            }
        }

    }


    single<ProductApi> {
        ProductApiImpl(
            client = get()
        )

    }

}
