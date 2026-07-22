Dưới đây là nội dung đã được bổ sung thêm quy tắc **luôn chờ thông minh trước khi click hoặc assert**:

---

### 1. Phân Tách Logic Theo Tầng (Separation of Concerns)

* **Locators (`*Locators.java`):** Chỉ lưu trữ danh sách các phần tử (đường dẫn, text, type,...) tuyệt đối không chứa logic code xử lý.
* **Pages (`*Page.java`):** Chứa các hành động tương tác (Actions như click, nhập text) và các hàm kiểm tra kết quả (Verifications).
* **Tests (`*Test.java`):** Chỉ gọi các hàm từ Page ra để chạy kịch bản TestNG, không viết logic tìm kiếm phần tử hay xử lý giao diện ở đây.

### 2. Logic Xử Lý Pass / Fail Chuẩn Xác

* **Tránh Pass Ảo:** Không dùng `try-catch` nuốt lỗi hoặc dùng lệnh tìm kiếm đơn thuần khiến test case luôn đi qua.
* **Ép Buộc Trạng Thái:** Phải kiểm tra trạng thái hiển thị thực tế (`isDisplayed()`) hoặc dùng vòng lặp polling chờ element. Nếu quá thời gian không thấy, **bắt buộc ném ngoại lệ (`throw new AssertionError(...)`)** hoặc dùng `Assert.assertTrue` để TestNG ghi nhận trạng thái **FAIL** đúng lúc.

### 3. Quy Tắc Chờ Đợi & Tương Tác Thông Minh (Wait Strategy)

* **Hạn chế `Thread.sleep()`:** Tránh dùng sleep cứng nhắc gây chậm và phát sinh lỗi ảo (flaky test).
* **Chờ thông minh trước khi Click/Assert:** **Luôn chủ động chờ phần tử xuất hiện và sẵn sàng tương tác** (dùng Explicit Wait hoặc vòng lặp polling kiểm tra trạng thái hiển thị) *trước* khi thực hiện hành động `click()` hoặc thực hiện lệnh `assert`, đặc biệt quan trọng với các ứng dụng nền tảng Flutter.

### 4. Quản Lý Dữ Liệu & Cấu Hình

* **Không Hardcode:** Tuyệt đối không để cứng tài khoản, mật khẩu hay thông số thiết bị trong code.
* Đưa toàn bộ thông tin cấu hình và dữ liệu test vào file `config.properties`, file JSON hoặc truyền qua TestNG DataProvider.