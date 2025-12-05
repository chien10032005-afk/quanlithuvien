package com.example.baitapvenha_api
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.DELETE
import com.example.baitapvenha_api.Task
import com.example.baitapvenha_api.TaskDetail
interface TaskApiService {

    // 1. Lấy tất cả các Tasks (GET | https://amock.io/api/researchUTH/tasks)
    @GET("tasks")
    suspend fun getTasks(): TaskListResponse
    // 2. Lấy chi tiết một Task (GET | https://amock.io/api/researchUTH/task/1)
    @GET("task/{id}")
    suspend fun getTaskDetail(@Path("id") taskId: Int): TaskDetail

    // 3. Xóa một Task (DEL | https://amock.io/api/researchUTH/task/1)
    @DELETE("task/{id}")
    suspend fun deleteTask(@Path("id") taskId: Int)
}