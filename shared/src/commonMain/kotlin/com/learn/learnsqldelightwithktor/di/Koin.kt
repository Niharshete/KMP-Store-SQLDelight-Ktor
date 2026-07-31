package com.learn.learnsqldelightwithktor.di

import org.koin.core.module.Module

val appModules = listOf(

    networkModule,

    databaseModule,

    dataSourceModule,

    repositoryModule,

    useCaseModule,

    viewModelModule

)