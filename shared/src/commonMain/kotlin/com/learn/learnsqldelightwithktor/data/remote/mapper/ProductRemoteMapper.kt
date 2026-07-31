package com.learn.learnsqldelightwithktor.data.remote.mapper

import com.learn.learnsqldelightwithktor.data.remote.dto.ProductDto
import com.learn.learnsqldelightwithktor.domain.model.Product
import com.learn.learnsqldelightwithktor.domain.model.Rating


fun ProductDto.toDomain(): Product {

    return Product(

        id = id,

        title = title,

        price = price,

        description = description,

        category = category,

        image = image,

        rating = Rating(

            rate = rating.rate,

            count = rating.count

        )

    )
}
