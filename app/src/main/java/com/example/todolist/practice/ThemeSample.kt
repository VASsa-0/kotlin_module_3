package com.example.todolist.practice

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolist.ui.theme.Module3Theme

@Composable
fun ThemeSample() {
    val systemDark = isSystemInDarkTheme()
    var darkTheme by rememberSaveable { mutableStateOf(systemDark) }
    ThemeContent(darkTheme = darkTheme, onThemeChange = { darkTheme = it })
}

@Composable
private fun ThemeContent(darkTheme: Boolean, onThemeChange: (Boolean) -> Unit) {
    Module3Theme(darkTheme = darkTheme) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column {
                Surface(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (darkTheme) "Тёмная тема" else "Светлая тема",
                            style = MaterialTheme.typography.displayMedium
                        )
                        Switch(checked = darkTheme, onCheckedChange = onThemeChange)
                    }
                }
                ListSample(Modifier.weight(1f))
            }
        }
    }
}

@Preview(name = "Светлая тема", widthDp = 390, heightDp = 630)
@Composable
private fun LightThemePreview() {
    ThemeContent(darkTheme = false, onThemeChange = {})
}

@Preview(name = "Тёмная тема", widthDp = 390, heightDp = 630)
@Composable
private fun DarkThemePreview() {
    ThemeContent(darkTheme = true, onThemeChange = {})
}
