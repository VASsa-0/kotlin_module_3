package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavHost(viewModel: TodoViewModel) {
    val navController = rememberNavController()
    val todos by viewModel.todos.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TodoListScreen(
                todos = todos,
                onOpenTodo = { id -> navController.navigate("detail/$id") },
                onToggleTodo = viewModel::onToggleTodo
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id")
            TodoDetailScreen(
                todo = todos.find { it.id == id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
