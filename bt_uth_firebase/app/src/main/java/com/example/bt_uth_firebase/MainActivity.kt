package com.example.bt_uth_firebase

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CameraAlt
// SỬA LỖI: Import tất cả từ Material 3
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ĐÃ SỬA: Import R từ package của bạn
import com.example.bt_uth_firebase.R
// ĐÃ SỬA: Import Theme từ package của bạn
import com.example.bt_uth_firebase.ui.theme.Bt_uth_firebaseTheme

// Import thư viện Firebase
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

// Import thư viện Coil để tải ảnh (QUAN TRỌNG)
import coil.compose.rememberAsyncImagePainter

class MainActivity : ComponentActivity() {

    // Khai báo Firebase Auth
    private val auth: FirebaseAuth by lazy { Firebase.auth }

    // Khai báo Google Sign-In Client
    private val googleSignInClient: GoogleSignInClient by lazy {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            // Yêu cầu token, lấy từ file R (do google-services.json tự động tạo ra)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        GoogleSignIn.getClient(this, gso)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bt_uth_firebaseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Truyền auth và googleSignInClient vào AppNavigator
                    AppNavigator(auth = auth, googleSignInClient = googleSignInClient)
                }
            }
        }
    }
}

/**
 * Hàm điều hướng
 */
@Composable
fun AppNavigator(auth: FirebaseAuth, googleSignInClient: GoogleSignInClient) {
    // Lấy user hiện tại từ Firebase
    var currentUser by remember { mutableStateOf(auth.currentUser) }
    val context = LocalContext.current

    // Hàm xử lý đăng nhập thành công
    val onLoginSuccess: () -> Unit = {
        currentUser = auth.currentUser
        Toast.makeText(context, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
    }

    // Hàm xử lý đăng xuất
    val onLogout: () -> Unit = {
        auth.signOut()
        googleSignInClient.signOut()
        currentUser = null
        Toast.makeText(context, "Đã đăng xuất", Toast.LENGTH_SHORT).show()
    }

    // Nếu đã đăng nhập (currentUser != null) -> vào Profile
    // Nếu chưa -> vào Login
    if (currentUser == null) {
        LoginScreen(
            googleSignInClient = googleSignInClient,
            onLoginSuccess = onLoginSuccess
        )
    } else {
        ProfileScreen(
            onBack = onLogout // Nút "Back" giờ sẽ là "Logout"
        )
    }
}


/**
 * MÀN HÌNH LOGIN (ĐÃ CẬP NHẬT LÊN MATERIAL 3)
 */
@Composable
fun LoginScreen(
    googleSignInClient: GoogleSignInClient,
    onLoginSuccess: () -> Unit
) {
    val lightBlueBg = Color(0xFFE3F2FD)
    val context = LocalContext.current
    val auth = Firebase.auth

    // Tạo một ActivityResultLauncher để nhận kết quả từ màn hình đăng nhập Google
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
        onResult = { result ->
            // Kết quả trả về từ Google
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                // Lấy tài khoản Google thành công
                val account = task.getResult(ApiException::class.java)!!
                Log.d("FirebaseLogin", "Google Sign-In thành công: ${account.id}")

                // Dùng tài khoản Google để xác thực với Firebase
                val credential = GoogleAuthProvider.getCredential(account.idToken!!, null)
                auth.signInWithCredential(credential)
                    .addOnCompleteListener { firebaseTask ->
                        if (firebaseTask.isSuccessful) {
                            // Đăng nhập Firebase thành công -> gọi callback
                            Log.d("FirebaseLogin", "Firebase Sign-In thành công")
                            onLoginSuccess()
                        } else {
                            // Đăng nhập Firebase thất bại
                            Log.w("FirebaseLogin", "Firebase Sign-In thất bại", firebaseTask.exception)
                            Toast.makeText(context, "Lỗi đăng nhập Firebase.", Toast.LENGTH_SHORT).show()
                        }
                    }
            } catch (e: ApiException) {
                // Đăng nhập Google thất bại
                Log.w("FirebaseLogin", "Google Sign-In thất bại", e)
                Toast.makeText(context, "Lỗi đăng nhập Google: ${e.statusCode}", Toast.LENGTH_SHORT).show()
            }
        }
    )

    // Hàm để gọi khi bấm nút
    val signIn: () -> Unit = {
        val signInIntent = googleSignInClient.signInIntent
        launcher.launch(signInIntent)
    }

    // Giao diện (đã sửa M3)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // Dùng màu theme
            .padding(horizontal = 24.dp)
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(2f))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = lightBlueBg),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_uth),
                    contentDescription = "UTH Logo",
                    modifier = Modifier.height(80.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "SmartTasks",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary // Dùng colorScheme
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "A simple and efficient to-do app",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Welcome",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground // Dùng màu theme
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Ready to explore? Log in to get started.",
            fontSize = 16.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Nút Google Sign-In
        Button(
            // GỌI HÀM SIGN_IN KHI BẤM
            onClick = { signIn() },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(30.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.google_logo),
                contentDescription = "Google Logo",
                modifier = Modifier.size(24.dp),
                tint = Color.Unspecified
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "SIGN IN WITH GOOGLE", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.weight(2f))

        Text(
            text = "© UTHSmartTasks",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier
                .padding(bottom = 24.dp)
                .navigationBarsPadding()
        )
    }
}


/**
 * MÀN HÌNH PROFILE (ĐÃ CẬP NHẬT LÊN MATERIAL 3)
 */
@OptIn(ExperimentalMaterial3Api::class) // Cần thêm dòng này cho TopAppBar
@Composable
fun ProfileScreen(onBack: () -> Unit) { // onBack giờ là onLogout
    // Lấy thông tin user từ Firebase
    val currentUser = Firebase.auth.currentUser

    // Điền thông tin từ Firebase (nếu có)
    var name by remember { mutableStateOf(currentUser?.displayName ?: "No Name") }
    var email by remember { mutableStateOf(currentUser?.email ?: "no-email@example.com") }
    var dob by remember { mutableStateOf("23/05/1995") } // Firebase Auth không lưu ngày sinh

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = { onBack() }) { // Bấm để đăng xuất
                        Icon(
                            Icons.Filled.ArrowBackIosNew,
                            contentDescription = "Back/Logout"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                modifier = Modifier.statusBarsPadding()
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Ảnh Profile (lấy từ Firebase nếu có)
            Box(
                modifier = Modifier.size(120.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                // Dùng Coil để tải ảnh từ URL của Google
                Image(
                    painter = rememberAsyncImagePainter(
                        model = currentUser?.photoUrl ?: R.drawable.profile_pic,
                        placeholder = painterResource(id = R.drawable.profile_pic) // Ảnh mặc định
                    ),
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .border(2.dp, Color.White, CircleShape)
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.CameraAlt,
                        contentDescription = "Edit Photo",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Các trường thông tin
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                readOnly = true, // Không cho sửa email
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = dob,
                onValueChange = { dob = it },
                label = { Text("Date of Birth") },
                trailingIcon = {
                    Icon(Icons.Filled.CalendarToday, "Date Picker")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Nút "Back" giờ là "Logout"
            Button(
                onClick = { onBack() },
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary, // Đổi màu
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                // Đổi chữ "Back" thành "Logout"
                Text(text = "Back", fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ** QUAN TRỌNG: Thư viện tải ảnh (COIL) **
// Code ProfileScreen ở trên có dùng `rememberAsyncImagePainter`.
// Bạn cần chắc chắn đã thêm thư viện này vào `build.gradle.kts (app)`:
//
// dependencies {
//    ...
//    implementation(libs.coil.compose) // Dựa theo file .toml
// }
//
// Và thêm định nghĩa vào `libs.versions.toml`
// [versions]
// coil = "2.6.0"
//
// [libraries]
// coil-compose = { module = "io.coil-kt:coil-compose", version.ref = "coil" }
//
// Sau đó "Sync Now"
// (Bạn xem lại hướng dẫn tôi gửi về Firebase, phần cuối có nói về COIL)


@Preview(showBackground = true, name = "Login Screen")
@Composable
fun LoginScreenPreview() {
    Bt_uth_firebaseTheme {
        // Preview sẽ không hoạt động hoàn chỉnh vì cần logic Firebase
        // LoginScreen(googleSignInClient = ..., onLoginSuccess = {})
    }
}

@Preview(showBackground = true, name = "Profile Screen")
@Composable
fun ProfileScreenPreview() {
    Bt_uth_firebaseTheme {
        ProfileScreen(onBack = {})
    }
}