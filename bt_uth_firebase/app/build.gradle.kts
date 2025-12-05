plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.bt_uth_firebase"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.bt_uth_firebase"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    // Các thư viện AndroidX và Compose cơ bản của bạn
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3) // Cần cho giao diện M3
    implementation(libs.androidx.compose.foundation) // Đã thêm
    implementation(libs.androidx.compose.material.icons.extended) // Đã thêm

    // Thư viện Coil (tải ảnh)
    implementation(libs.coil.compose) // Đã thêm

    // --- PHẦN FIREBASE ĐÃ SỬA ---

    // 1. Dùng BOM từ file .toml (sử dụng version 33.1.0)
    implementation(platform(libs.firebase.bom)) // <- SỬA LỖI Ở ĐÂY

    // 2. Thêm thư viện Auth (BOM sẽ tự quản lý version)
    implementation(libs.firebase.auth) // <- DÒNG CÒN THIẾU

    // 3. Thêm thư viện Google Sign-In (BOM sẽ tự quản lý version)
    implementation(libs.play.services.auth) // <- DÒNG CÒN THIẾU

    // 4. Thêm Analytics (BOM cũng tự quản lý version)
    implementation("com.google.firebase:firebase-analytics")

    // --- HẾT PHẦN FIREBASE ---

    // Các thư viện test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}