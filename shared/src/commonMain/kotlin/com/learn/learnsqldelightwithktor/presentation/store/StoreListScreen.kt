package com.learn.learnsqldelightwithktor.presentation.store

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.learn.learnsqldelightwithktor.ProductStates.ProductsStates
import com.learn.learnsqldelightwithktor.presentation.component.FilterSection
import com.learn.learnsqldelightwithktor.presentation.component.ProductItem
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun StoreListScreen(
    viewModel: StoreViewModel = koinViewModel()
) {


    val state by viewModel.uiState.collectAsState()

    val filter by viewModel.filter.collectAsState()



    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {


        // Title

        Text(

            text = "Store",

            modifier = Modifier
                .fillMaxWidth(),

            textAlign = TextAlign.Center,

            style = MaterialTheme.typography.displaySmall.copy(

                fontFamily = FontFamily.Cursive

            )

        )



        Spacer(
            modifier = Modifier.height(20.dp)
        )


        // Refresh Button

        Button(

            onClick = {

                viewModel.refreshProducts()

            },

            modifier = Modifier.fillMaxWidth()

        ) {


            Icon(

                imageVector = Icons.Default.Refresh,

                contentDescription = null

            )


            Spacer(
                modifier = Modifier.height(4.dp)
            )


            Text(
                text = "Refresh Products"
            )


        }



        Spacer(
            modifier = Modifier.height(20.dp)
        )



        FilterSection(

            selectedRating = filter.minRating,

            onRatingSelected = { rating ->

                viewModel.updateRatingFilter(rating)

            }

        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )



        when (val result = state) {


            ProductsStates.Idle -> {


                Text(

                    text = "No products loaded",

                    modifier = Modifier.align(
                        Alignment.CenterHorizontally
                    )

                )


            }


            ProductsStates.Loading -> {


                LinearProgressIndicator(

                    modifier = Modifier.fillMaxWidth()

                )


            }


            is ProductsStates.Error -> {


                Text(

                    text = result.message,

                    color = MaterialTheme.colorScheme.error

                )


            }


            is ProductsStates.Success -> {


                LazyColumn(

                    modifier = Modifier.fillMaxSize(),

                    verticalArrangement = Arrangement.spacedBy(12.dp)

                ) {


                    items(

                        items = result.product

                    ) { product ->


                        ProductItem(

                            product = product

                        )


                    }


                }


            }


        }


    }


}
