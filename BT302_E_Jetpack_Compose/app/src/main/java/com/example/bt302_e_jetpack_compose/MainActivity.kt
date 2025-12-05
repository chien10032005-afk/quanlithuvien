package com.example.bt302_e_jetpack_compose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bt302_e_jetpack_compose.ui.theme.Bt302_e_jetpack_composeTheme
import androidx.compose.runtime.mutableIntStateOf
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bt302_e_jetpack_composeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // Sử dụng mutableIntStateOf cho kiểu Int
    var counter by remember { mutableIntStateOf(0) } // Quản lý trạng thái

    Column(
        verticalArrangement = Arrangement.SpaceEvenly, // Sắp xếp các phần tử
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxHeight().fillMaxWidth() // Chiếm toàn bộ không gian
    ) {
        Text(
            text = stringResource(id = R.string.counter_text), // Hiển thị tiêu đề
            fontSize = 44.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            text = counter.toString(), // Hiển thị giá trị counter
            fontSize = 54.sp,
            fontWeight = FontWeight.Bold,
        )
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly, // Sắp xếp các nút
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = { counter++ } // Tăng counter khi nhấn
            ) {
                Text(
                    text = stringResource(id = R.string.plus),
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp),
                )
            }
            Button(
                onClick = {
                    if (counter > 0) { // Chỉ giảm nếu counter > 0
                        counter-- // Giảm counter khi nhấn
                    }
                }
            ) {
                Text(
                    text = stringResource(id = R.string.minus),
                    fontSize = 44.sp,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    Bt302_e_jetpack_composeTheme {
        MainScreen(modifier = Modifier.padding(20.dp))
    }
}