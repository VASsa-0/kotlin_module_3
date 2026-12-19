package com.example.todolist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.navigation.TodoNavHost
import com.example.todolist.practice.AdaptiveScreen
import com.example.todolist.practice.CounterScreen
import com.example.todolist.practice.ListSample
import com.example.todolist.practice.NavigationSample
import com.example.todolist.practice.ThemeSample
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        val todoFactory = TodoViewModel.factory(
            TodoRepositoryImpl(TodoJsonDataSource(applicationContext))
        )
        setContent {
            val windowSize = calculateWindowSizeClass(this)
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ModuleTasks(
                        windowWidth = windowSize.widthSizeClass,
                        todoFactory = todoFactory
                    )
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    private companion object {
        const val TAG = "Module3Lifecycle"
    }
}

private val taskNames = listOf(
    "Задание 1. Прокручиваемый список",
    "Задание 2. Тема приложения",
    "Задание 3. Жизненный цикл Activity",
    "Задание 4. Счётчик",
    "Задание 5. Навигация",
    "Задание 6. Адаптивный интерфейс",
    "Задание 7. TodoList"
)

@Composable
private fun ModuleTasks(
    windowWidth: WindowWidthSizeClass,
    todoFactory: ViewModelProvider.Factory
) {
    var assignment by rememberSaveable { mutableIntStateOf(0) }
    BackHandler(enabled = assignment != 0) { assignment = 0 }

    when (assignment) {
        0 -> Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Модуль 3", style = MaterialTheme.typography.headlineMedium)
            taskNames.forEachIndexed { index, name ->
                OutlinedButton(
                    onClick = { assignment = index + 1 },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(name)
                }
            }
        }

        1 -> ListSample(Modifier.fillMaxSize())
        2 -> ThemeSample()
        3 -> Text("Жизненный цикл Activity", modifier = Modifier.padding(16.dp))
        4 -> CounterScreen()
        5 -> NavigationSample()
        6 -> AdaptiveScreen(windowWidth)
        7 -> {
            val todoViewModel: TodoViewModel = viewModel(factory = todoFactory)
            TodoNavHost(todoViewModel)
        }
    }
}
