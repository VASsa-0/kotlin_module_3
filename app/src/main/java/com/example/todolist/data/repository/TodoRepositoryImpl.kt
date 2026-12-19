package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(private val dataSource: TodoJsonDataSource) : TodoRepository {
    private val mutex = Mutex()
    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        loadTodos()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            todos = loadTodos().map { todo ->
                if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
            }
        }
    }

    private suspend fun loadTodos(): List<TodoItem> {
        val current = todos ?: withContext(Dispatchers.IO) {
            dataSource.getTodos().map { it.toDomain() }
        }
        todos = current
        return current
    }
}
