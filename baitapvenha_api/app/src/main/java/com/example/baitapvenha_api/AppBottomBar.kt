package com.example.baitapvenha_api

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.CalendarMonth // 💡 Sửa lỗi CalendarMonth
import androidx.compose.material.icons.filled.Description // 💡 Sửa lỗi Description
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

// 💡 ĐÃ THÊM: Định nghĩa Data Class BottomNavItem
data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val isFabPlaceholder: Boolean = false // Đánh dấu là vị trí giữ chỗ cho FAB
)

// 💡 ĐÃ THÊM: Biến items sử dụng Data Class vừa định nghĩa
val items = listOf(
    BottomNavItem("Home", Icons.Filled.Home, "home_route"),
    BottomNavItem("Calendar", Icons.Filled.CalendarMonth, "calendar_route"),
    BottomNavItem("Add", Icons.Filled.Add, "add_route", isFabPlaceholder = true),
    BottomNavItem("Files", Icons.Filled.Description, "files_route"),
    BottomNavItem("Settings", Icons.Filled.Settings, "settings_route"),
)

@Composable
fun AppBottomBar(
    currentRoute: String,
    onItemClick: (String) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 5.dp
    ) {
        items.forEach { item ->
            val isSelected = item.route == currentRoute

            NavigationBarItem(
                selected = isSelected,
                onClick = { onItemClick(item.route) },
                icon = {
                    if (item.isFabPlaceholder) {
                        // Vị trí giữ chỗ cho FAB (24.dp là kích thước Icon chuẩn)
                        Spacer(modifier = Modifier.size(24.dp))
                    } else {
                        Icon(item.icon, contentDescription = item.title)
                    }
                },
                label = {
                    if (!item.isFabPlaceholder) {
                        Text(item.title, style = MaterialTheme.typography.labelSmall)
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = if (item.isFabPlaceholder) Color.Transparent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                )
            )
        }
    }
}