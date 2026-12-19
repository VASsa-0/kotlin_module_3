package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun openTodoList() {
        composeTestRule.onNodeWithText("Задание 7. TodoList").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun displaysThreeTasksFromJson() {
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxChangesStatus() {
        val checkbox = composeTestRule.onNodeWithTag("todo-checkbox-1")
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithText("Выполнено").assertIsDisplayed()
    }

    @Test
    fun opensDetailAndReturnsToList() {
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeTestRule.onNodeWithText("Не выполнено").assertIsDisplayed()

        composeTestRule.onNodeWithText("Назад").performClick()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
