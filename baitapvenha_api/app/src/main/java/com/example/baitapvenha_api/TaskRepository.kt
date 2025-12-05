package com.example.baitapvenha_api

// 💡 CẦN CÓ CÁC IMPORT NÀY
import com.example.baitapvenha_api.Task
import com.example.baitapvenha_api.TaskDetail

class TaskRepository(private val apiService: TaskApiService) {

    // Lấy danh sách Tasks từ API
    // 💡 ĐÃ SỬA: Gọi TaskApiService.getTasks() trả về TaskListResponse, sau đó trích xuất .tasks
    suspend fun getTasks(): List<Task> {
        return apiService.getTasks().tasks
    }

    // Lấy chi tiết Task
    suspend fun getTaskDetail(taskId: Int): TaskDetail {
        return apiService.getTaskDetail(taskId)
    }

    // Xóa Task
    suspend fun deleteTask(taskId: Int) {
        apiService.deleteTask(taskId)
    }
}