package com.learn.learnsqldelightwithktor.data.remote.datasource

import com.learn.learnsqldelightwithktor.data.remote.api.ProductApi
import com.learn.learnsqldelightwithktor.data.remote.mapper.toDomain
import com.learn.learnsqldelightwithktor.domain.model.Product

interface ProductRemoteDataSource {


    suspend fun getProducts(): List<Product>


    suspend fun getProductById(
        id: Int
    ): Product

}

class ProductRemoteDataSourceImpl(
    private val api: ProductApi
) : ProductRemoteDataSource {


    override suspend fun getProducts(): List<Product> {


        return api
            .getProducts()
            .map {
                it.toDomain()

            }

    }


    override suspend fun getProductById(
        id: Int
    ): Product {


        return api
            .getProductById(id)
            .toDomain()

    }

}