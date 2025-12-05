// TaskViewModelFactory.kt
package com.example.baitapvenha_api
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
// THÊM DÒNG IMPORT NÀY:
import com.example.baitapvenha_api.provideTaskViewModelFactory

class TaskViewModelFactory(private val repository: TaskRepository) : ViewModelProvider.Factory {

    // Hàm này sẽ tạo ViewModel khi được gọi
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            // Trả về TaskViewModel với Repository đã được inject
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

// Hàm tiện ích để dễ dàng gọi Factory trong Composable
fun provideTaskViewModelFactory(): TaskViewModelFactory {
    // Khởi tạo Repository bằng API Service đã tạo trước đó
    val repository = TaskRepository(RetrofitClient.apiService)
    return TaskViewModelFactory(repository)
}