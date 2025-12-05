package com.example.baitapvenha_api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.baitapvenha_api.ui.theme.Baitapvenha_apiTheme
import com.example.baitapvenha_api.TaskViewModel
import com.example.baitapvenha_api.TaskDetailScreen
import com.example.baitapvenha_api.TaskListScreen
import com.example.baitapvenha_api.provideTaskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Baitapvenha_apiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Sửa lỗi Unresolved reference 'TaskViewModel' và 'provideTaskViewModelFactory'
    val viewModel: TaskViewModel = viewModel(factory = provideTaskViewModelFactory())

    NavHost(
        navController = navController,
        startDestination = "list_screen"
    ) {

        composable("list_screen") {
            // Sửa lỗi Unresolved reference 'TaskListScreen'
            TaskListScreen(
                viewModel = viewModel,
                onTaskClick = { taskId ->
                    navController.navigate("detail_screen/$taskId")
                }
            )
        }

        composable(
            route = "detail_screen/{taskId}",
            arguments = listOf(navArgument("taskId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: return@composable

            // Sửa lỗi Unresolved reference 'TaskDetailScreen' và 'deleteTask'
            TaskDetailScreen(
                taskId = taskId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onDelete = {
                    viewModel.deleteTask(taskId) // Sửa lỗi deleteTask
                    navController.popBackStack()
                }
            )
        }
    }
}