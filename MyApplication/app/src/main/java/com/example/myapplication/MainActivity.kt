package com.example.mycomposeapp // Thay bằng package name của bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidxass.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapp.ui.theme.MyComposeAppTheme // Thay bằng tên theme của bạn

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyComposeAppTheme {
                // A surface container using the 'background' color from the theme
                androidx.compose.material3.Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    ReadyScreen()
                }
            }
        }
    }
}

@Composable
fun ReadyScreen() {
    // Column để sắp xếp các thành phần theo chiều dọc
    androidx.compose.foundation.layout.Column(
        modifier = Modifier
            .fillMaxSize() // Chiếm toàn bộ không gian màn hình
            .padding(horizontal = 32.dp), // Thêm padding trái phải
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center, // Căn giữa các thành phần theo chiều dọc
        horizontalAlignment = Alignment.CenterHorizontally // Căn giữa theo chiều ngang
    ) {
        // Logo (Bạn cần thêm file ảnh logo vào thư mục res/drawable)
        // Giả sử bạn có file tên là `jetpack_compose_logo.png`
        Image(
            painter = painterResource(id = R.drawable.jetpack_compose_logo), // <-- THÊM ẢNH VÀO ĐÂY
            contentDescription = "Jetpack Compose Logo",
            modifier = Modifier.size(120.dp)
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(48.dp)) // Khoảng trống

        // Tiêu đề "Jetpack Compose"
        androidx.compose.material3.Text(
            text = "Jetpack Compose",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp)) // Khoảng trống

        // Đoạn văn bản mô tả
        androidx.compose.material3.Text(
            text = "Jetpack Compose is a modern UI toolkit for building native Android applications using a declarative programming approach.",
            fontSize = 16.sp,
            textAlign = TextAlign.Center, // Căn giữa văn bản
            color = Color.Gray
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(100.dp)) // Khoảng trống lớn trước nút bấm

        // Nút "I'm ready"
        androidx.compose.material3.Button(
            onClick = { /* Xử lý sự kiện khi nhấn nút */ },
            modifier = Modifier
                .fillMaxWidth() // Chiếm hết chiều rộng
                .height(56.dp), // Chiều cao của nút
            shape = RoundedCornerShape(28.dp), // Bo tròn góc nút
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = Color(0xFF007AFF) // Màu nền xanh dương
            )
        ) {
            androidx.compose.material3.Text(
                text = "I'm ready",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White // Màu chữ trắng
            )
        }
    }
}

// Hàm này để xem trước giao diện trong Android Studio mà không cần chạy app
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    MyComposeAppTheme {
        ReadyScreen()
    }
}
