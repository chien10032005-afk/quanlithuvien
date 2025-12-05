package com.example.baitapvenha_api

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
// 💡 Sửa lỗi Unresolved reference 'viewModel'
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    taskId: Int,
    // Sửa lỗi Unresolved reference 'viewModel'
    viewModel: TaskViewModel = viewModel(factory = provideTaskViewModelFactory()),
    onBack: () -> Unit,
    onDelete: () -> Unit
) {
    LaunchedEffect(taskId) {
        viewModel.fetchTaskDetail(taskId)
    }

    val detailState by viewModel.taskDetail.collectAsState()

    Scaffold(
        topBar = {
            // Sửa lỗi Unresolved reference 'DetailTopBar'
            DetailTopBar(onBack = onBack, onDelete = onDelete)
        }
    ) { paddingValues ->

        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            when (detailState) {
                is UiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is UiState.Error -> Text("Lỗi tải chi tiết: ${(detailState as UiState.Error).message}", Modifier.align(Alignment.Center))
                is UiState.Success -> {
                    // Sửa lỗi Unresolved reference 'TaskDetailContent'
                    TaskDetailContent((detailState as UiState.Success).data)
                }
                is UiState.Empty -> Text("Không tìm thấy Task", Modifier.align(Alignment.Center))
            }
        }
    }
}

// ----------------- CÁC COMPOSE PHỤ (ĐÃ BỔ SUNG) -----------------

@Composable
fun TaskDetailContent(detail: TaskDetail) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // ... (Code hiển thị Title, Description, Tags, Subtasks, Attachments) ...
        Text(detail.task.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(4.dp))
        Text(detail.task.description, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Spacer(Modifier.height(16.dp))
        TaskTagsRow(detail.task)
        Spacer(Modifier.height(24.dp))
        Text("Subtasks", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        detail.subtasks.forEach { subtask -> SubtaskItem(subtask) }
        Spacer(Modifier.height(24.dp))
        Text("Attachments", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        detail.attachments.forEach { attachment -> AttachmentItem(attachment) }
        Spacer(Modifier.height(50.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTopBar(onBack: () -> Unit, onDelete: () -> Unit) {
    TopAppBar(
        title = { Text("Detail") },
        navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Back") }
        },
        actions = {
            IconButton(onClick = onDelete) { Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Color(0xFFFF9800)) }
        }
    )
}

@Composable
fun TaskTagsRow(task: Task) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        TagItem(label = "Category", value = task.category, color = Color(0xFFF7E4D3))
        TagItem(label = "Status", value = task.status, color = Color(0xFFD4E7F7))
        TagItem(label = "Priority", value = task.priority, color = Color(0xFFFFD4D4))
    }
}
// ... (Các hàm TagItem, SubtaskItem, AttachmentItem tương tự đã hướng dẫn)
@Composable
fun TagItem(label: String, value: String, color: Color) { /* ... Code TagItem ... */ }
@Composable
fun SubtaskItem(subtask: Subtask) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = subtask.isCompleted, onCheckedChange = { /* TODO: Xử lý */ })
        Spacer(Modifier.width(8.dp))
        Text(subtask.title, style = MaterialTheme.typography.bodyMedium)
    }
}
@Composable
fun AttachmentItem(attachment: Attachment) {
    Card(onClick = { /* TODO: Xử lý mở file */ }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(painter = painterResource(id = android.R.drawable.ic_menu_upload), contentDescription = "Attachment")
            Spacer(Modifier.width(8.dp))
            Text(attachment.name, style = MaterialTheme.typography.bodyMedium)
        }
    }
}