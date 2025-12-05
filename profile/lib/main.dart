import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      // Tắt banner "Debug" ở góc trên bên phải
      debugShowCheckedModeBanner: false,
      home: MyFirstScreen(),
    );
  }
}

class MyFirstScreen extends StatefulWidget {
  const MyFirstScreen({super.key});

  @override
  State<MyFirstScreen> createState() => _MyFirstScreenState();
}

class _MyFirstScreenState extends State<MyFirstScreen> {
  // 1. Tạo một biến để lưu trữ văn bản sẽ thay đổi.
  // Ban đầu, nó có giá trị là "Hello".
  String _message = "Hihi";

  // 2. Tạo một hàm để xử lý sự kiện khi nút được nhấn.
  void _updateMessage() {
    // 3. Dùng setState để thông báo cho Flutter rằng state đã thay đổi.
    // Flutter sẽ tự động build lại giao diện với giá trị mới.
    setState(() {
      _message = "Phuc ne<3";
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      // Center dùng để căn giữa tất cả nội dung vào chính giữa màn hình
      body: Center(
        // Column dùng để sắp xếp các widget con theo chiều dọc
        child: Column(
          // Căn giữa các widget con trong Column theo trục dọc
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            // Widget Text thứ nhất, không thay đổi
            const Text(
              'My First App',
              style: TextStyle(
                fontSize: 20,
                fontWeight: FontWeight.bold,
              ),
            ),

            // Thêm một khoảng trống nhỏ
            const SizedBox(height: 60),

            // Widget Text thứ hai, hiển thị giá trị của biến _message
            Text(
              _message,
              style: const TextStyle(
                fontSize: 22,
              ),
            ),

            // Thêm một khoảng trống lớn hơn
            const SizedBox(height: 40),

            // Widget Button
            ElevatedButton(
              // Khi nhấn vào nút, gọi hàm _updateMessage
              onPressed: _updateMessage,
              style: ElevatedButton.styleFrom(
                // Tùy chỉnh màu sắc và kích thước cho giống với hình
                  backgroundColor: Colors.blue, // Màu nền của nút
                  foregroundColor: Colors.white, // Màu chữ của nút
                  padding: const EdgeInsets.symmetric(horizontal: 40, vertical: 15),
                  textStyle: const TextStyle(
                      fontSize: 30,
                      fontWeight: FontWeight.bold
                  )
              ),
              child: const Text('Say Hi!'),
            ),
          ],
        ),
      ),
    );
  }
}