package com.example.todolist.practice

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

internal data class ListCard(
    @DrawableRes val imageResource: Int,
    val title: String,
    val description: String
)

internal val cardList = listOf(
    ListCard(R.drawable.card_1, "Crunchy Cat Luna", "Normal cat"),
    ListCard(R.drawable.card_2, "Wide Cat", "idk"),
    ListCard(R.drawable.card_3, "Big floppa", "Carcal"),
    ListCard(R.drawable.card_4, "Uni", "Munchkin cat"),
    ListCard(R.drawable.card_5, "Jinx", "Jinx"),
    ListCard(R.drawable.card_6, "Bingus", "Sphinx cat"),
    ListCard(R.drawable.card_7, "Paws at you", "Meimei edit"),
    ListCard(R.drawable.card_8, "Uni", "Uni"),
    ListCard(R.drawable.card_9, "Greed", "Apple cat"),
    ListCard(R.drawable.card_10,"Meimei","Probably munchkin")

)

@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = cardList) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(item.imageResource),
                        contentDescription = item.title,
                        modifier = Modifier
                            .size(128.dp)
                            .clip(MaterialTheme.shapes.large),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = item.title, style = MaterialTheme.typography.titleLarge)
                        Text(text = item.description, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}
