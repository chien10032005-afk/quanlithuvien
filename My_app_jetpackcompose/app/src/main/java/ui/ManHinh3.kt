
package com.example.my_app_jetpackcompose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
// 2. THÊM DÒNG IMPORT NÀY ĐỂ SỬ DỤNG MÀU
import com.example.my_app_jetpackcompose.ui.theme.DarkBlueText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextDetailScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Text Detail", color = DarkBlueText) }, // <-- Lỗi đã sửa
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            StyledText()
        }
    }
}

@Composable
fun StyledText() {
    Text(
        text = buildAnnotatedString {
            append("The quick ")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontSize = 32.sp)) {
                append("Brown")
            }
            append(" fox jumps ")
            withStyle(style = SpanStyle(fontStyle = FontStyle.Italic)) {
                append("over")
            }
            append(" the ")
            withStyle(style = SpanStyle(textDecoration = TextDecoration.Underline)) {
                append("lazy")
            }
            append(" dog.")
        },
        fontSize = 28.sp,
        lineHeight = 40.sp,
        textAlign = TextAlign.Start,
        color = Color.Black
    )
}