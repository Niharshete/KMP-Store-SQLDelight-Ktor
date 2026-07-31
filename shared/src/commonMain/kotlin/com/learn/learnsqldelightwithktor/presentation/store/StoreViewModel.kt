package com.learn.learnsqldelightwithktor.presentation.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learn.learnsqldelightwithktor.ProductStates.ProductsStates
import com.learn.learnsqldelightwithktor.domain.filter.ProductFilter
import com.learn.learnsqldelightwithktor.domain.filter.SortType
import com.learn.learnsqldelightwithktor.domain.usecase.GetProductsUseCase
import com.learn.learnsqldelightwithktor.domain.usecase.RefreshProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StoreViewModel(
    private val getProductsUseCase: GetProductsUseCase,
    private val refreshProductsUseCase: RefreshProductsUseCase

) : ViewModel() {


    private val _uiState =
        MutableStateFlow<ProductsStates>(ProductsStates.Idle)


    val uiState =
        _uiState.asStateFlow()


    private val _filter =
        MutableStateFlow(ProductFilter())


    val filter =
        _filter.asStateFlow()



    init {

        observeProducts()

    }



    private fun observeProducts() {

        viewModelScope.launch {


            _filter
                .flatMapLatest { filter ->


                    getProductsUseCase(filter)


                }
                .collect { products ->


                    _uiState.value =
                        ProductsStates.Success(products)


                }


        }


    }



    fun refreshProducts() {


        viewModelScope.launch {


            try {


                _uiState.value =
                    ProductsStates.Loading



                refreshProductsUseCase()



            } catch (e: Exception) {


                _uiState.value =
                    ProductsStates.Error(
                        e.message ?: "Something went wrong"
                    )


            }


        }


    }



    fun updateRatingFilter(
        rating: Double?
    ) {


        _filter.update {


            it.copy(
                minRating = rating
            )


        }


    }



    fun updateSortFilter(
        sortType: SortType
    ) {


        _filter.update {


            it.copy(
                sortBy = sortType
            )


        }


    }


}
