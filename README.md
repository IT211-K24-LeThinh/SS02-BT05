# Làm thế nào để bạn thiết kế các API endpoints để đại diện cho 3 điều ước, sử dụng các HTTP Methods phù hợp?
- Dùng api endpoint là POST /wishes cho tất cả điều ước 

# Bạn sẽ chọn loại mã trạng thái HTTP nào cho các trường hợp điều ước thành công, hết lượt hoặc bị từ chối do vi phạm quy tắc (ví dụ: 'không thể ước thêm điều ước' hoặc 'ước rằng bạn giàu có là một điều ước không hợp lệ, thần đèn chỉ có thể giúp bạn tìm việc tốt hơn'
Thành công: 201 Created
Hết lượt điều ước 403 Forbidden
Điều ước vi phạm quy tắc nghiệp vụ: 422 Unprocessable Entity
Request sai: 400 Bad Request

# Làm thế nào để bạn lưu trữ và truy xuất lịch sử điều ước?
API lấy lịch sử điều ước:
GET /users/{userId}/wishes

