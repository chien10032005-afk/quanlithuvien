package com.example.xulymangapi.model

// Import thư viện SerializedName để ánh xạ tên
import com.google.gson.annotations.SerializedName

data class Product(
    // 1. Sửa "Int" thành "String"
    @SerializedName("id")
    val id: String,

    @SerializedName("name")
    val name: String,

    // 2. Sửa "String" thành "Int"
    @SerializedName("price")
    val price: Int,

    @SerializedName("description")
    val description: String,

    // 3. Sửa tên biến "image" thành "imageUrl"
    //    Và dùng @SerializedName để khớp với "image_url" của API
    @SerializedName("image_url")
    val imageUrl: String
)