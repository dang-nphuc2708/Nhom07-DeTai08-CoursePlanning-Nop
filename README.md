# Đề tài 8: Lập kế hoạch học tập theo môn tiên quyết (Course Planning)

- **Môn học:** Cấu trúc dữ liệu và Giải thuật (DSA)
- **Lớp:** 01
- **Nhóm:** 07

## Thành viên nhóm

| STT | MSSV | Họ và tên |
| :---: | :---: | :--- |
| 1 | 25162098 | Đặng Nguyên Phúc |
| 2 | 25162114 | Bùi Cao Phương Thảo |
| 3 | 25162105 | Trần Thị Anh Quyên |
| 4 | 25162125 | Trần Ngọc Hồng Trúc |

## 1. Giới thiệu

Chương trình Java console mô phỏng bài toán lập kế hoạch học tập theo môn tiên quyết bằng đồ thị có hướng, gồm các chức năng chính:
- Biểu diễn môn học và quan hệ tiên quyết bằng **danh sách kề tự cài đặt bằng mảng**.
- Phát hiện chu trình và sắp xếp tô-pô bằng **thuật toán Kahn** sử dụng **hàng đợi FIFO tự cài đặt bằng mảng** (không dùng `ArrayList`, `LinkedList`, `Queue`).
- Phân chia môn học vào từng học kỳ thỏa mãn quan hệ tiên quyết và giới hạn tín chỉ tối đa.

## 2. Cấu trúc thư mục

```text
Course_Planning_DoAn/
├── src/
│   ├── Course.java           # Thông tin môn học
│   ├── DirectedGraph.java    # Đồ thị có hướng (danh sách kề bằng mảng)
│   ├── ArrayQueue.java       # Hàng đợi FIFO bằng mảng
│   ├── TopologicalSort.java  # Sắp xếp tô-pô & phát hiện chu trình
│   ├── SemesterPlanner.java  # Lập kế hoạch học kỳ theo giới hạn tín chỉ
│   ├── Main.java             # Nhập dữ liệu, tích hợp và hiển thị kết quả
│   └── TestProgram.java      # Kiểm thử tự động (10 test cases) và đo thời gian
├── data/
│   ├── valid.txt             # Dữ liệu hợp lệ
│   ├── cycle.txt             # Dữ liệu có chu trình tiên quyết
│   └── credit_limit.txt      # Dữ liệu vượt giới hạn tín chỉ
├── report/
│   ├── Nhom07_DeTai08_BaoCao.docx
│   └── Nhom07_DeTai08_Slide.pdf
├── .gitignore
└── README.md
```

## 3. Yêu cầu môi trường & Cách chạy

- **Yêu cầu:** JDK 8 trở lên (đã kiểm thử trên OpenJDK 21), mã nguồn lưu UTF-8, không dùng thư viện ngoài (chỉ dùng `java.util.Scanner`).

### Biên dịch
Mở terminal tại thư mục gốc dự án (tạo thư mục `out` nếu chưa có bằng `mkdir out`):

```shell
javac -encoding UTF-8 -d out src/*.java
```

### Chạy chương trình
- **Nhập dữ liệu thủ công:**
  ```shell
  java -cp out Main
  ```
- **Chạy với file dữ liệu mẫu (CMD / Git Bash / Linux / macOS):**
  ```shell
  java -cp out Main < data/valid.txt
  java -cp out Main < data/cycle.txt
  java -cp out Main < data/credit_limit.txt
  ```
- **Chạy với file dữ liệu mẫu trên Windows PowerShell:**
  ```powershell
  cmd /c "java -cp out Main < data/valid.txt"
  cmd /c "java -cp out Main < data/cycle.txt"
  cmd /c "java -cp out Main < data/credit_limit.txt"
  ```
- **Chạy kiểm thử tự động & đo thời gian thực nghiệm:**
  ```shell
  java -cp out TestProgram
  ```

## 4. Định dạng dữ liệu đầu vào

| Dòng | Nội dung | Điều kiện |
| :--- | :--- | :--- |
| 1 | `n` (số lượng môn học) | `n > 0` |
| 2 → `n + 1` | `<Mã môn> <Tín chỉ> <Tên môn>` | Mã không trùng, không khoảng trắng; tín chỉ > 0 |
| `n + 2` | `m` (số quan hệ tiên quyết) | `m >= 0` |
| `m` dòng tiếp | `u v` (học `u` trước `v`) | `u, v ∈ [0, n - 1]`, không trùng cạnh |
| Dòng cuối | `maxCredits` | Tín chỉ tối đa mỗi học kỳ (`> 0`) |

## 5. Kết quả kiểm thử nhanh với dữ liệu mẫu

- **`data/valid.txt`:** Hợp lệ — Thứ tự tô-pô `A B C D`, chia thành 3 học kỳ (HK1: `A, B` [6/6 TC]; HK2: `C` [3/6 TC]; HK3: `D` [3/6 TC]).
- **`data/cycle.txt`:** Có chu trình `A → C → D → A` — Chương trình cảnh báo phát hiện chu trình và dừng lập kế hoạch.
- **`data/credit_limit.txt`:** Môn 3 TC vượt giới hạn 2 TC/kỳ — Có thứ tự tô-pô `A B C D` nhưng thông báo không thể lập kế hoạch học kỳ.
- **`TestProgram`:** Chạy 10 ca kiểm thử tự động (từ đồ thị cơ bản, chu trình, self-loop đến đồ thị 100 đỉnh) và đo thời gian trung bình trên các bộ dữ liệu `V = 50, 200, 500, 1000`.

## 6. Độ phức tạp thuật toán

- **Hàng đợi (`ArrayQueue`):** Thao tác thêm và lấy $O(1)$.
- **Sắp xếp tô-pô & phát hiện chu trình:** $O(V + E)$.
- **Lập kế hoạch học kỳ:** $O(S \cdot V + E)$ (với $S$ là số học kỳ; đảm bảo đúng điều kiện tiên quyết và giới hạn tín chỉ).