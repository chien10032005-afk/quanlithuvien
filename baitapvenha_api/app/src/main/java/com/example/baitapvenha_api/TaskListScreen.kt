// TaskListScreen.kt
package com.example.baitapvenha_api
// ... (Các import cần thiết)
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baitapvenha_api.R // Đảm bảo import R
import com.example.baitapvenha_api.TaskListView
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    viewModel: TaskViewModel = viewModel(factory = provideTaskViewModelFactory()),
    onTaskClick: (taskId: Int) -> Unit
) {
    val state by viewModel.tasksState.collectAsState()

    // 💡 SỬA ĐỔI: Thêm FAB và vị trí FAB vào Scaffold
    Scaffold(
        topBar = { ListTopBar() },
        bottomBar = {
            // Tích hợp Bottom Bar (Giả định 'home_route' là đang được chọn)
            AppBottomBar(currentRoute = "home_route", onItemClick = { /* TODO: Xử lý Navigation*/ })
        },
        floatingActionButton = {
            // Nút FAB thực tế
            FloatingActionButton(
                onClick = { /* TODO: Xử lý thêm Task mới */ },
                containerColor = Color(0xFF007AFF) // Màu xanh dương giống ảnh
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Task", tint = Color.White)
            }
        },
        floatingActionButtonPosition = FabPosition.Center // Đặt FAB vào giữa Bottom Bar
    ) { paddingValues ->

        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            when (state) {
                is UiState.Loading -> { CircularProgressIndicator(Modifier.align(Alignment.Center)) }
                is UiState.Empty -> { EmptyTaskView(Modifier.align(Alignment.Center)) }
                is UiState.Error -> {
                    Text(
                        text = "Lỗi: ${(state as UiState.Error).message}",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.error
                    )
                }
                is UiState.Success -> { TaskListView(tasks = (state as UiState.Success).data, onTaskClick = onTaskClick) }
            }
        }
    }
}

// --- COMPOSE CHO TOP BAR ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListTopBar() {
    // Top App Bar tùy chỉnh
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // 1. Logo UTH SmartTasks
                Image(
                    painter = painterResource(id = R.drawable.ic_uth_logo),
                    contentDescription = "UTH Logo",
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(8.dp))
                // 2. Tên Ứng dụng
                Column {
                    Text("UTH SmartTasks", style = MaterialTheme.typography.titleMedium)
                    Text("A simple and efficient to-do app", style = MaterialTheme.typography.labelSmall)
                }
            }
        },
        actions = {
            // 3. Icon Chuông thông báo
            IconButton(onClick = { /* TODO: Xử lý thông báo */ }) {
                Icon(
                    Icons.Filled.Notifications,
                    contentDescription = "Notifications",
                    tint = Color(0xFFFF9800) // Màu cam giống ảnh
                )
            }
        }
    )
}

// ... (Các hàm EmptyTaskView và TaskListView giữ nguyên như bản sửa trước)
@Composable
fun EmptyTaskView(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_sleepy_clipboard),
            contentDescription = "No Tasks Yet",
            modifier = Modifier.size(96.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text("No Tasks Yet!", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            "Stay productive—add something to do",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
    }
}
// ...