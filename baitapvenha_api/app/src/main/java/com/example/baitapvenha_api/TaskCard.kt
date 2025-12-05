// TaskCard.kt (Chỉ là một ví dụ mẫu cơ bản)
package com.example.baitapvenha_api
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(task: Task, onClick: () -> Unit) {
    // 1. Logic xác định màu nền dựa trên Category
    val cardColor = when (task.category) {
        "Work" -> Color(0xFFF9D1D5) // Hồng nhạt (Giống ảnh)
        "Fitness" -> Color(0xFFD3F9D1) // Xanh lá nhạt (Giống ảnh)
        else -> Color(0xFFD1E3F9) // Mặc định: Xanh dương nhạt
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 2. Checkbox
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { /* TODO: Xử lý cập nhật trạng thái */ },
                modifier = Modifier.align(Alignment.Top).size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // 3. Nội dung Task
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black
                )
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                // 4. Status và Date/Time ở dưới
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Status: ${task.status}", style = MaterialTheme.typography.labelSmall)
                    Text("${task.time} ${task.date}", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}