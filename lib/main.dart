import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      debugShowCheckedModeBanner: false,
      home: EmailValidationScreen(),
    );
  }
}

class EmailValidationScreen extends StatefulWidget {
  const EmailValidationScreen({super.key});

  @override
  State<EmailValidationScreen> createState() => _EmailValidationScreenState();
}

class _EmailValidationScreenState extends State<EmailValidationScreen> {
  // Controller để lấy dữ liệu từ TextField
  final TextEditingController _emailController = TextEditingController();

  // Biến để lưu trữ thông báo kết quả
  String _message = '';
  // Biến để lưu màu sắc của thông báo (đỏ cho lỗi, xanh cho thành công)
  Color _messageColor = Colors.red;

  // --- ĐÂY LÀ HÀM ĐÃ ĐƯỢC NÂNG CẤP ---
  void _validateEmail() {
    final String email = _emailController.text.trim();

    // Sử dụng Regular Expression để kiểm tra định dạng email chuẩn
    // Khuôn mẫu này yêu cầu có ký tự trước @, có tên miền và có phần đuôi (.com, .vn...)
    final bool isEmailValid = RegExp(
        r"^[a-zA-Z0-9.a-zA-Z0-9.!#$%&'*+-/=?^_`{|}~-]+@[a-zA-Z0-9]+\.[a-zA-Z]+")
        .hasMatch(email);

    // Cập nhật giao diện
    setState(() {
      // 1. Kiểm tra rỗng
      if (email.isEmpty) {
        _message = 'Email không hợp lệ';
        _messageColor = Colors.red;
      }
      // 2. Dùng Regex để kiểm tra định dạng
      else if (!isEmailValid) {
        _message = 'Email không đúng định dạng';
        _messageColor = Colors.red;
      }
      // 3. Nếu hợp lệ
      else {
        _message = 'Bạn đã nhập email hợp lệ';
        _messageColor = Colors.green;
      }
    });
  }

  // Dọn dẹp controller
  @override
  void dispose() {
    _emailController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Email'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(20.0),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text(
              'Thực hành 02',
              style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold),
            ),
            const SizedBox(height: 40),
            TextField(
              controller: _emailController,
              keyboardType: TextInputType.emailAddress,
              decoration: const InputDecoration(
                labelText: 'Email',
                border: OutlineInputBorder(),
              ),
            ),
            const SizedBox(height: 16),
            if (_message.isNotEmpty)
              Text(
                _message,
                style: TextStyle(
                  color: _messageColor,
                  fontSize: 16,
                ),
              ),
            const SizedBox(height: 24),
            SizedBox(
              width: double.infinity,
              child: ElevatedButton(
                onPressed: _validateEmail,
                style: ElevatedButton.styleFrom(
                  backgroundColor: Colors.blue,
                  foregroundColor: Colors.white,
                  padding: const EdgeInsets.symmetric(vertical: 16),
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(30),
                  ),
                ),
                child: const Text(
                  'Kiểm tra',
                  style: TextStyle(fontSize: 18),
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}