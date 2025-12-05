import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      // Tắt banner "Debug"
      debugShowCheckedModeBanner: false,
      home: PracticeScreen(),
    );
  }
}

class PracticeScreen extends StatefulWidget {
  const PracticeScreen({super.key});

  @override
  State<PracticeScreen> createState() => _PracticeScreenState();
}

class _PracticeScreenState extends State<PracticeScreen> {
  // Controller để lấy dữ liệu từ TextField
  final TextEditingController _textController = TextEditingController();

  // Biến lưu trữ số lượng button cần tạo
  int _itemCount = 0;
  // Biến lưu trữ thông báo lỗi
  String? _errorMessage;

  // Hàm xử lý logic khi nhấn nút "Tạo"
  void _generateList() {
    // Dùng int.tryParse để chuyển đổi chuỗi sang số một cách an toàn
    // Nếu chuyển đổi thất bại (người dùng nhập chữ), nó sẽ trả về null
    final int? count = int.tryParse(_textController.text);

    // Cập nhật lại trạng thái của UI
    setState(() {
      // Kiểm tra nếu count là null (nhập sai) hoặc là số <= 0
      if (count == null || count <= 0) {
        _errorMessage = 'Dữ liệu bạn nhập không hợp lệ';
        _itemCount = 0; // Xóa danh sách cũ nếu có
      } else {
        // Nếu nhập đúng, gán số lượng và xóa thông báo lỗi
        _errorMessage = null;
        _itemCount = count;
      }
    });
  }

  // Dọn dẹp controller khi widget bị hủy để tránh rò rỉ bộ nhớ
  @override
  void dispose() {
    _textController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Thực hành 02'),
        backgroundColor: Colors.white,
        elevation: 1,
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // Hàng chứa TextField và Nút
            Row(
              children: [
                // TextField chiếm phần lớn không gian
                Expanded(
                  child: TextField(
                    controller: _textController,
                    // Hiển thị bàn phím số cho người dùng
                    keyboardType: TextInputType.number,
                    decoration: const InputDecoration(
                      hintText: 'Nhập vào số lượng',
                      border: OutlineInputBorder(),
                    ),
                  ),
                ),
                const SizedBox(width: 16),
                // Nút "Tạo"
                ElevatedButton(
                  onPressed: _generateList,
                  style: ElevatedButton.styleFrom(
                    backgroundColor: Colors.blue,
                    foregroundColor: Colors.white,
                    padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
                  ),
                  child: const Text('Tạo'),
                ),
              ],
            ),
            const SizedBox(height: 16),

            // Hiển thị thông báo lỗi nếu _errorMessage không phải là null
            if (_errorMessage != null)
              Text(
                _errorMessage!,
                style: const TextStyle(color: Colors.red, fontSize: 16),
              ),

            // Vùng hiển thị danh sách các button
            // Dùng Expanded để ListView chiếm hết phần không gian còn lại
            Expanded(
              child: ListView.builder(
                itemCount: _itemCount,
                itemBuilder: (BuildContext context, int index) {
                  return Container(
                    margin: const EdgeInsets.only(bottom: 8.0),
                    child: ElevatedButton(
                      onPressed: () {},
                      style: ElevatedButton.styleFrom(
                        backgroundColor: Colors.red,
                        foregroundColor: Colors.white,
                        padding: const EdgeInsets.symmetric(vertical: 12),
                      ),
                      // Hiển thị số thứ tự bắt đầu từ 1
                      child: Text('${index + 1}'),
                    ),
                  );
                },
              ),
            ),
          ],
        ),
      ),
    );
  }
}