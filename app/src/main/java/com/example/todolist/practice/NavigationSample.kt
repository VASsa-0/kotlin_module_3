package com.example.todolist.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private enum class Screen {
    Home,
    Details
}

@Composable
fun NavigationSample() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.name) {
        composable(Screen.Home.name) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Home", style = MaterialTheme.typography.headlineSmall)
                Button(onClick = { navController.navigate(Screen.Details.name) }) {
                    Text("Перейти на экран Details")
                }
            }
        }
        composable(Screen.Details.name) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Details", style = MaterialTheme.typography.headlineSmall)
                Text("Информационный экран приложения")
            }
        }
    }
}
