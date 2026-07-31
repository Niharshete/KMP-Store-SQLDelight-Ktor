package com.learn.learnsqldelightwithktor.data.remote.api

import com.learn.learnsqldelightwithktor.data.remote.dto.ProductDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get


interface ProductApi {

    suspend fun getProducts(): List<ProductDto>


    suspend fun getProductById(
        id: Int
    ): ProductDto

}

class ProductApiImpl(
    private val client: HttpClient
) : ProductApi {


    override suspend fun getProducts(): List<ProductDto> {


        return client
            .get(
                "https://fakestoreapi.com/products"
            )
            .body()

    }


    override suspend fun getProductById(
        id: Int
    ): ProductDto {


        return client
            .get(
                "https://fakestoreapi.com/products/$id"
            )
            .body()

    }

}