package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStream

class TodoJsonDataSource(private val openFile: () -> InputStream) {
    constructor(context: Context) : this({ context.assets.open("todos.json") })

    private val gson = Gson()

    fun getTodos(): List<TodoItemDto> {
        val json = openFile().bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return gson.fromJson(json, type)
    }
}
