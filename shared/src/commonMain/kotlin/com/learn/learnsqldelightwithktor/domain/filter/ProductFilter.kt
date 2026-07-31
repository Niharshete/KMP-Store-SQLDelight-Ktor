package com.learn.learnsqldelightwithktor.domain.filter

data class ProductFilter(
    val minRating: Double? = null,
    val sortBy: SortType = SortType.NONE
)


enum class SortType {
    NONE,
    PRICE_LOW_HIGH,
    PRICE_HIGH_LOW,
    RATING_HIGH_LOW
}
