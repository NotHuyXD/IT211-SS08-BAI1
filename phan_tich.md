# PHÂN TÍCH BÀI TẬP TỔNG HỢP 1 - INVENTORY MANAGEMENT SYSTEM

## 1. Vấn đề hiện tại

Hệ thống quản lý kho đang bị rối mã vì nhiều logic phụ như kiểm tra quyền, ghi log, đo thời gian thực thi bị viết trực tiếp trong tầng Service.

Điều này gây ra:

- Code Tangling: logic nghiệp vụ bị trộn với logic bảo mật, logging, performance.
- Code Scattering: cùng một loại logic như ghi log hoặc kiểm tra quyền bị rải rác nhiều nơi.
- Khó bảo trì: khi thay đổi quy tắc log hoặc bảo mật phải sửa nhiều method.
- Service không còn sạch, khó đọc và khó test.

## 2. Thiết kế luồng xử lý

Client/Postman
→ Controller
→ AOP Aspect
→ Service
→ Repository
→ Database

## 3. Vai trò từng tầng

### Controller

Controller nhận request từ client, lấy dữ liệu từ body và header:

- X-User
- X-Role

Sau đó Controller gọi Service.

Controller không xử lý quyền, không ghi log nghiệp vụ, không đo thời gian.

### AOP

AOP xử lý các tác vụ cắt ngang:

- Security Check: chặn STAFF khi gọi deleteProduct.
- Activity Logging: ghi log sau khi stockIn hoặc stockOut thành công.
- Performance Tracking: đo thời gian chạy inspectInventory.

### Service

Service chỉ giữ logic nghiệp vụ cốt lõi:

- Gọi repository để tăng/giảm số lượng tồn kho.
- Gọi repository để tính tổng kho.
- Gọi repository để xóa sản phẩm.

### Repository

Repository thao tác database.

Đối với stockIn và stockOut, bắt buộc dùng JPQL Update với @Modifying và @Transactional, không lấy entity Product lên bộ nhớ rồi save lại.

## 4. Lý do dùng AOP

AOP giúp tách các logic phụ ra khỏi Service. Nhờ đó Service sạch hơn, dễ bảo trì hơn và tuân thủ tốt nguyên tắc Separation of Concerns.

Các logic như kiểm tra quyền, logging và đo hiệu năng không thuộc nghiệp vụ chính của quản lý tồn kho, nên nên được đưa vào Aspect.