
package com.example.my_app_jetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
// 2. THÊM DÒNG IMPORT NÀY ĐỂ SỬ DỤNG CÁC MÀU
import com.example.my_app_jetpackcompose.ui.theme.DarkBlueText
import com.example.my_app_jetpackcompose.ui.theme.LightBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIComponentListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("UI Components List", color = DarkBlueText) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item { SectionHeader("Display") }
            item {
                ComponentItem(
                    title = "Text",
                    description = "Displays text",
                    onClick = { navController.navigate("text_detail") }
                )
            }
            item { ComponentItem("Image", "Displays an image") {} }
            item { SectionHeader("Input") }
            item { ComponentItem("TextField", "Input field for text") {} }
            item { ComponentItem("PasswordField", "Input field for passwords") {} }
            item { SectionHeader("Layout") }
            item { ComponentItem("Column", "Arranges elements vertically") {} }
            item { ComponentItem("Row", "Arranges elements horizontally") {} }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = DarkBlueText,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}

@Composable
fun ComponentItem(title: String, description: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(LightBlue)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = DarkBlueText)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = description, fontSize = 14.sp, color = DarkBlueText.copy(alpha = 0.7f))
    }
}