package com.example.xulymangapi.network

import com.example.xulymangapi.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("product")
    suspend fun getProduct(): Product
}
