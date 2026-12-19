package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoCard

@Composable
fun TodoListScreen(todos: List<TodoItem>, onOpenTodo: (Int) -> Unit, onToggleTodo: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items = todos, key = { it.id }) { todo ->
            TodoCard(
                todo = todo,
                onOpen = { onOpenTodo(todo.id) },
                onToggle = { onToggleTodo(todo.id) }
            )
        }
    }
}
