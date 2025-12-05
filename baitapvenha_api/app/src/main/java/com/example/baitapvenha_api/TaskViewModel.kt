// TaskViewModel.kt
package com.example.baitapvenha_api
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.baitapvenha_api.Task
import com.example.baitapvenha_api.TaskDetail

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    // --- State cho Màn hình Danh sách (List Screen) ---
    // Sử dụng StateFlow để giữ trạng thái hiện tại (Loading, Empty, Success, Error)
    private val _tasksState = MutableStateFlow<UiState<List<Task>>>(UiState.Loading)
    val tasksState: StateFlow<UiState<List<Task>>> = _tasksState.asStateFlow()

    // --- State cho Màn hình Chi tiết (Detail Screen) ---
    private val _taskDetail = MutableStateFlow<UiState<TaskDetail>>(UiState.Loading)
    val taskDetail: StateFlow<UiState<TaskDetail>> = _taskDetail.asStateFlow()

    init {
        // Tự động tải danh sách ngay khi ViewModel được khởi tạo
        fetchTasks()
    }

    // GỌI API LẤY DANH SÁCH (GET /tasks)
    fun fetchTasks() {
        viewModelScope.launch {
            _tasksState.value = UiState.Loading // Báo cho UI: đang tải
            try {
                val tasks = repository.getTasks()
                _tasksState.value = if (tasks.isEmpty()) {
                    UiState.Empty // Dữ liệu trống -> Hiển thị EmptyView
                } else {
                    UiState.Success(tasks) // Dữ liệu có -> Hiển thị List
                }
            } catch (e: Exception) {
                // Xử lý lỗi kết nối
                _tasksState.value = UiState.Error("Tải dữ liệu thất bại: ${e.message}")
            }
        }
    }

    // GỌI API LẤY CHI TIẾT (GET /task/{id})
    fun fetchTaskDetail(taskId: Int) {
        viewModelScope.launch {
            _taskDetail.value = UiState.Loading
            try {
                val detail = repository.getTaskDetail(taskId)
                _taskDetail.value = UiState.Success(detail)
            } catch (e: Exception) {
                _taskDetail.value = UiState.Error("Tải chi tiết thất bại: ${e.message}")
            }
        }
    }

    // GỌI API XÓA (DEL /task/{id})
    fun deleteTask(taskId: Int) {
        viewModelScope.launch {
            try {
                repository.deleteTask(taskId)
                // Sau khi xóa, làm mới danh sách (quan trọng!)
                fetchTasks()
            } catch (e: Exception) {
                // ... Xử lý lỗi xóa
            }
        }
    }
}

// Sealed Class để mô tả các trạng thái khác nhau của UI
sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    object Empty : UiState<Nothing>()
    data class Success<out T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}