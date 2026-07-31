package com.learn.learnsqldelightwithktor.data.local.mapper

import com.learn.learnsqldelightwithktor.data.local.entity.ProductEntity
import com.learn.learnsqldelightwithktor.database.ProductDB
import com.learn.learnsqldelightwithktor.domain.model.Product
import com.learn.learnsqldelightwithktor.domain.model.Rating


// Local Entity -> Domain Model
fun ProductDB.toDomain(): Product {

    return Product(

        id = id.toInt(),

        title = title,

        price = price,

        description = description,

        category = category,

        image = image,

        rating = Rating(
            rate = ratingRate,
            count = ratingCount.toInt()
        )

    )
}


// Domain Model -> Local Entity
fun Product.toEntity(): ProductEntity {

    return ProductEntity(

        id = id,

        title = title,

        price = price,

        description = description,

        category = category,

        image = image,

        ratingRate = rating.rate,

        ratingCount = rating.count

    )
}
