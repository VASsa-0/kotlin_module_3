package com.example.todolist.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AdaptiveScreen(windowWidth: WindowWidthSizeClass) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val screenModifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(16.dp)

    when (windowWidth) {
        WindowWidthSizeClass.Compact -> Column(
            modifier = screenModifier,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ItemButtons(onSelect = { selectedIndex = it }, modifier = Modifier.fillMaxWidth())
            ItemDetails(cardList[selectedIndex], Modifier.fillMaxWidth())
        }

        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
            modifier = screenModifier,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ItemButtons(onSelect = { selectedIndex = it }, modifier = Modifier.weight(1f))
            ItemDetails(cardList[selectedIndex], Modifier.weight(1f))
        }
    }
}

@Composable
private fun ItemButtons(onSelect: (Int) -> Unit, modifier: Modifier) {
    Column(modifier = modifier) {
        Text("Список", style = MaterialTheme.typography.titleLarge)
        repeat(3) { index ->
            OutlinedButton(
                onClick = { onSelect(index) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(cardList[index].title)
            }
        }
    }
}

@Composable
private fun ItemDetails(item: ListCard, modifier: Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Детали", style = MaterialTheme.typography.titleLarge)
            Text(item.title)
            Text(item.description)
        }
    }
}

@Preview(name = "Compact", widthDp = 390, heightDp = 500)
@Composable
private fun CompactPreview() {
    MaterialTheme { Surface { AdaptiveScreen(WindowWidthSizeClass.Compact) } }
}

@Preview(name = "Medium", widthDp = 700, heightDp = 500)
@Composable
private fun MediumPreview() {
    MaterialTheme { Surface { AdaptiveScreen(WindowWidthSizeClass.Medium) } }
}

@Preview(name = "Expanded", widthDp = 900, heightDp = 500)
@Composable
private fun ExpandedPreview() {
    MaterialTheme { Surface { AdaptiveScreen(WindowWidthSizeClass.Expanded) } }
}
