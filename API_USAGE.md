# Actor RESTful API - Hướng dẫn sử dụng

## Tổng quan
API này cung cấp các chức năng CRUD (Create, Read, Update, Delete) cho bảng `actor` trong database Sakila.

## Cách chạy project

### 1. Khởi động MySQL Database
```bash
docker-compose up -d
```

### 2. Chạy Spring Boot Application
```bash
./mvnw spring-boot:run
```

API sẽ chạy tại: `http://localhost:8080`

## API Endpoints

### 1. Lấy danh sách tất cả actors
- **URL**: `GET /api/actors`
- **Response**: Danh sách tất cả actors
- **Example**:
```bash
curl -X GET http://localhost:8080/api/actors
```

### 2. Lấy thông tin chi tiết một actor
- **URL**: `GET /api/actors/{id}`
- **Response**: Thông tin chi tiết của actor
- **Example**:
```bash
curl -X GET http://localhost:8080/api/actors/1
```

### 3. Tạo actor mới
- **URL**: `POST /api/actors`
- **Body**: JSON với firstName và lastName
- **Example**:
```bash
curl -X POST http://localhost:8080/api/actors \
  -H "Content-Type: application/json" \
  -d '{"firstName": "John", "lastName": "Doe"}'
```

### 4. Cập nhật actor
- **URL**: `PUT /api/actors/{id}`
- **Body**: JSON với firstName và lastName mới
- **Example**:
```bash
curl -X PUT http://localhost:8080/api/actors/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Jane", "lastName": "Smith"}'
```

### 5. Xóa actor
- **URL**: `DELETE /api/actors/{id}`
- **Response**: 204 No Content nếu thành công
- **Example**:
```bash
curl -X DELETE http://localhost:8080/api/actors/1
```


## Response Codes

- **200 OK**: Thành công
- **201 Created**: Tạo mới thành công
- **204 No Content**: Xóa thành công
- **400 Bad Request**: Dữ liệu đầu vào không hợp lệ
- **404 Not Found**: Không tìm thấy actor
- **409 Conflict**: Actor đã tồn tại (khi tạo mới)
- **500 Internal Server Error**: Lỗi server

## Database Schema

Bảng `actor` có cấu trúc:
- `actor_id` (PK): ID diễn viên
- `first_name`: Tên
- `last_name`: Họ  
- `last_update`: Thời gian cập nhật cuối

## Lưu ý

1. API hỗ trợ CORS cho tất cả origins
2. Tất cả timestamps được tự động cập nhật
3. Không thể tạo actor trùng tên (first_name + last_name)
