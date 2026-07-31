package com.learn.learnsqldelightwithktor.data.local.datasource

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.learn.learnsqldelightwithktor.data.local.mapper.toDomain
import com.learn.learnsqldelightwithktor.data.local.mapper.toEntity
import com.learn.learnsqldelightwithktor.domain.model.Product
import com.learn.learnsqldelightwithktor.database.ProductDatabase
import com.learn.learnsqldelightwithktor.domain.filter.ProductFilter
import com.learn.learnsqldelightwithktor.domain.filter.SortType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface ProductLocalDataSource {

    fun getProductById(
        id: Int
    ): Flow<Product?>

    suspend fun insertProducts(
        products: List<Product>
    )

    suspend fun deleteProduct(
        id: Int
    )

    fun getProducts(
        filter: ProductFilter = ProductFilter()
    ): Flow<List<Product>>


}

class ProductLocalDataSourceImpl(
    private val database: ProductDatabase
) : ProductLocalDataSource {


    override fun getProductById(
        id: Int
    ): Flow<Product?> {

        return database
            .productDBQueries
            .selectProductById(
                id.toLong()
            ).asFlow()
            .mapToOneOrNull(Dispatchers.IO)
            .map { product ->
                product?.toDomain()
            }

    }


    override suspend fun insertProducts(
        products: List<Product>
    ) {

        database.transaction {

            products.forEach { product ->


                val entity = product.toEntity()


                database
                    .productDBQueries
                    .insertOrReplaceProduct(

                        id = entity.id.toLong(),

                        title = entity.title,

                        price = entity.price,

                        description = entity.description,

                        category = entity.category,

                        image = entity.image,

                        ratingRate = entity.ratingRate,

                        ratingCount = entity.ratingCount.toLong()

                    )

            }

        }

    }


    override suspend fun deleteProduct(
        id: Int
    ) {

        database
            .productDBQueries
            .deleteProduct(
                id.toLong()
            )

    }

    override fun getProducts(
        filter: ProductFilter
    ): Flow<List<Product>> {


        val query = when {


            filter.minRating != null &&
                    filter.sortBy == SortType.PRICE_LOW_HIGH -> {

                database.productDBQueries
                    .selectByMinimumRatingAndPriceLowHigh(
                        filter.minRating
                    )

            }


            filter.minRating != null &&
                    filter.sortBy == SortType.PRICE_HIGH_LOW -> {

                database.productDBQueries
                    .selectByMinimumRatingAndPriceHighLow(
                        filter.minRating
                    )

            }


            filter.minRating != null &&
                    filter.sortBy == SortType.RATING_HIGH_LOW -> {

                database.productDBQueries
                    .selectByMinimumRatingAndRatingHighLow(
                        filter.minRating
                    )

            }


            filter.minRating != null -> {

                database.productDBQueries
                    .selectByMinimumRating(
                        filter.minRating
                    )

            }


            filter.sortBy == SortType.PRICE_LOW_HIGH -> {

                database.productDBQueries
                    .sortByPriceLowHigh()

            }


            filter.sortBy == SortType.PRICE_HIGH_LOW -> {

                database.productDBQueries
                    .sortByPriceHighLow()

            }


            filter.sortBy == SortType.RATING_HIGH_LOW -> {

                database.productDBQueries
                    .sortByRatingHighLow()

            }


            else -> {

                database.productDBQueries
                    .selectAll()

            }

        }


        return query
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { products ->

                products.map {
                    it.toDomain()
                }

            }

    }


}