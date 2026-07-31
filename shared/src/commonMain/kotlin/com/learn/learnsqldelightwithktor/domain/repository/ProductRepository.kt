package com.learn.learnsqldelightwithktor.domain.repository

import com.learn.learnsqldelightwithktor.data.local.datasource.ProductLocalDataSource
import com.learn.learnsqldelightwithktor.data.remote.datasource.ProductRemoteDataSource
import com.learn.learnsqldelightwithktor.domain.filter.ProductFilter
import com.learn.learnsqldelightwithktor.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    fun getProductById(
        id: Int
    ): Flow<Product?>

    suspend fun refreshProducts()

    fun getProducts(
        filter: ProductFilter = ProductFilter()
    ): Flow<List<Product>>

}

class ProductRepositoryImpl(
    private val localDataSource: ProductLocalDataSource,
    private val remoteDataSource: ProductRemoteDataSource
) : ProductRepository {

    override fun getProducts(
        filter: ProductFilter
    ): Flow<List<Product>> {

        return localDataSource.getProducts(filter)

    }

    override fun getProductById(
        id: Int
    ): Flow<Product?> {

        return localDataSource.getProductById(id)

    }

    override suspend fun refreshProducts() {

        val products = remoteDataSource.getProducts()

        localDataSource.insertProducts(products)

    }

}