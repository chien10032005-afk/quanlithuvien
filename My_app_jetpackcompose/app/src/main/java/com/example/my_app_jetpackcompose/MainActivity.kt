
package com.example.my_app_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
// 2. SỬA LẠI ĐƯỜNG DẪN IMPORT VÀ TÊN THEME
import com.example.my_app_jetpackcompose.ui.theme.My_app_jetpackcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 3. TẤT CẢ GIAO DIỆN PHẢI NẰM BÊN TRONG setContent
        setContent {
            My_app_jetpackcomposeTheme { // Sử dụng đúng tên Theme của bạn
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation() // Gọi hàm điều hướng chính ở đây
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(navController = navController)
        }
        composable("component_list") {
            UIComponentListScreen(navController = navController)
        }
        composable("text_detail") {
            TextDetailScreen(navController = navController)
        }
    }
}