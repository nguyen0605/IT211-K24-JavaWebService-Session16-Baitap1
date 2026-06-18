# BT1 - Hello Spring Security và cơ chế mặc định

## API kiểm thử
- `GET /api/v1/employees`

## Dữ liệu mẫu
Hệ thống trả về 3 nhân viên:
- Nguyễn Công Hưởng
- Phạm Tuấn Bình
- Nguyễn Văn A

## Kịch bản kiểm thử
1. Gọi `GET http://localhost:8080/api/v1/employees` khi chưa đăng nhập.
   - Kết quả mong đợi: `401 Unauthorized`.
2. Mở console chạy ứng dụng và tìm dòng:
   - `Using generated security password: ...`
3. Dùng Basic Auth:
   - Username: `user`
   - Password: chuỗi mật khẩu sinh tự động trong console
4. Gọi lại API.
   - Kết quả mong đợi: `200 OK` và danh sách nhân viên.

## Log cần chú ý
- Log hướng dẫn khi ứng dụng khởi động.
- Log mặc định của Spring Security sinh mật khẩu.
- Log khi API `/api/v1/employees` được gọi thành công.

