package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCasesTest {
    private val repository = TodoRepositoryImpl(TodoJsonDataSource {
        requireNotNull(javaClass.classLoader?.getResourceAsStream("todos.json"))
    })
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(3, getTodos().size)
    }

    @Test
    fun toggleTodoChangesIsCompleted() = runBlocking {
        val firstTask = getTodos().first()
        assertFalse(firstTask.isCompleted)

        toggleTodo(firstTask.id)
        assertTrue(getTodos().first().isCompleted)

        toggleTodo(firstTask.id)
        assertFalse(getTodos().first().isCompleted)
    }
}
