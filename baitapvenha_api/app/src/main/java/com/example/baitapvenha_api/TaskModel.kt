// TaskModel.kt
package com.example.baitapvenha_api
// Lớp đại diện cho một Task trong danh sách
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val category: String, // Ví dụ: Work, Fitness
    val status: String,   // Ví dụ: In Progress, Pending
    val priority: String, // Ví dụ: High
    val date: String,     // Định dạng ngày
    val time: String,     // Định dạng giờ
    val isCompleted: Boolean,
)
data class TaskListResponse(
    // Bạn cần kiểm tra JSON trả về. Nếu danh sách nằm trong trường "data", dùng val data.
    // Nếu danh sách nằm trong trường "tasks", dùng val tasks.
    // Ta giả định API trả về: { "tasks": [...] }
    val tasks: List<Task>
)

// Lớp đại diện cho chi tiết Task (khi gọi GET /task/{id})
data class TaskDetail(
    val task: Task,
    val subtasks: List<Subtask>,
    val attachments: List<Attachment>
)

// Lớp con: Subtask
data class Subtask(
    val id: Int,
    val title: String,
    val isCompleted: Boolean
)

// Lớp con: Attachment
data class Attachment(
    val name: String, // Tên file, ví dụ: document_1_0.pdf
    val url: String // Link tải file
)