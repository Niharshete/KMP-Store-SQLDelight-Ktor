package com.learn.learnsqldelightwithktor.data.local.entity

data class ProductEntity(

    val id: Int,

    val title: String,

    val price: Double,

    val description: String,

    val category: String,

    val image: String,

    val ratingRate: Double,

    val ratingCount: Int

)