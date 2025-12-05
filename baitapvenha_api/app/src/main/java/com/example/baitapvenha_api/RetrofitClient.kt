import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.baitapvenha_api.TaskApiService

object RetrofitClient {
    // Địa chỉ cơ sở (BASE_URL) của API
    private const val BASE_URL = "https://amock.io/api/researchUTH/"

    val apiService: TaskApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // Thêm converter để xử lý JSON
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TaskApiService::class.java)
    }
}