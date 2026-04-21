Phần 1 – Phân tích

Việc đưa các thông số như tên bệnh viện, hotline, địa chỉ IP Database vào file application.properties thay vì viết cứng trong code Java có nhiều lợi ích:

- Tách biệt cấu hình và logic: Code tập trung vào xử lý nghiệp vụ, còn thông số cấu hình nằm riêng, dễ quản lý.

- Dễ bảo trì: Khi bệnh viện đổi tên hoặc hotline, chỉ cần sửa một chỗ trong file cấu hình, không phải tìm và sửa ở nhiều file Java.

- Triển khai linh hoạt: Có thể dùng nhiều file cấu hình khác nhau cho môi trường dev, test, production mà không cần đổi code.

- Giảm rủi ro lỗi: Tránh việc quên sửa ở một file Java nào đó dẫn đến dữ liệu không đồng bộ.