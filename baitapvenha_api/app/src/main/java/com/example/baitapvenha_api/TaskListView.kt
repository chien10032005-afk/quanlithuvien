// TaskListView.kt

package com.example.baitapvenha_api

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// 💡 FIX 1: Import the specific Task data class
import com.example.baitapvenha_api.Task // Assuming Task is at the top level in TaskModel.kt
// OR: import com.example.baitapvenha_api.TaskModel.Task
// Use the top line if your data classes are defined globally.

// 💡 FIX 2: Import the Composable used inside (TaskCard)
import com.example.baitapvenha_api.TaskCard // Needed to fix TaskCard call


@Composable
fun TaskListView(tasks: List<Task>, onTaskClick: (taskId: Int) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp)
    ) {
        items(tasks, key = { it.id }) { task ->
            TaskCard(task = task, onClick = { onTaskClick(task.id) })
        }
    }
}