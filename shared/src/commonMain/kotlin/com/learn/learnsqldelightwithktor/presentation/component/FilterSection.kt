package com.learn.learnsqldelightwithktor.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.learn.learnsqldelightwithktor.domain.filter.SortType

@Composable
fun FilterSection(
    selectedRating: Double?,
    onRatingSelected: (Double?) -> Unit,
) {

    Column {


        Text(
            text = "Rating",
            style = MaterialTheme.typography.titleMedium
        )


        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {


            FilterChip(
                selected = selectedRating == 4.0,
                onClick = {
                    onRatingSelected(4.0)
                },
                label = {

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            tint = Color(0xFFFFC107),
                            modifier = Modifier.size(18.dp)
                        )

                        Text("4+")

                    }

                }
            )


            FilterChip(
                selected = selectedRating == 3.0,
                onClick = {
                    onRatingSelected(3.0)
                },
                label = {

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            tint = Color(0xFFFFC107),
                            modifier = Modifier.size(18.dp)
                        )

                        Text("3+")

                    }

                }
            )


            FilterChip(
                selected = selectedRating == null,
                onClick = {
                    onRatingSelected(null)
                },
                label = {
                    Text("All")
                }
            )


        }


        Spacer(
            modifier = Modifier.height(12.dp)
        )


    }

}