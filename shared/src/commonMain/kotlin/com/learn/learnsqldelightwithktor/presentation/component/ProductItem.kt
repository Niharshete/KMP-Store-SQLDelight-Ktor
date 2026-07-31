package com.learn.learnsqldelightwithktor.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.learn.learnsqldelightwithktor.domain.model.Product


@Composable
fun ProductItem(
    product: Product
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),

        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {


        Row(
            modifier = Modifier
                .padding(12.dp)
        ) {


            // Product Image

            AsyncImage(

                model = product.image,

                contentDescription = product.title,

                modifier = Modifier
                    .size(100.dp)
                    .clip(
                        RoundedCornerShape(12.dp)
                    )

            )


            Spacer(
                modifier = Modifier.width(12.dp)
            )


            // Product Details

            Column(
                modifier = Modifier.weight(1f)
            ) {


                Text(

                    text = product.title,

                    style = MaterialTheme.typography.titleMedium,

                    maxLines = 2

                )


                Spacer(
                    modifier = Modifier.height(8.dp)
                )


                Text(

                    text = "$${product.price}",

                    style = MaterialTheme.typography.bodyLarge,

                    color = MaterialTheme.colorScheme.primary

                )


                Spacer(
                    modifier = Modifier.height(4.dp)
                )


                Text(

                    text = product.category,

                    style = MaterialTheme.typography.bodyMedium

                )


                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107)
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        "${product.rating.rate} (${product.rating.count})"
                    )
                }


            }

        }

    }

}
