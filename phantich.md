# BÀI 4: PHÂN TÍCH - SO SÁNH CHIẾN LƯỢC XỬ LÝ NGOẠI LỆ

## Bảng so sánh @RestControllerAdvice vs @AfterThrowing

| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|---|---|---|
| **Phạm vi hoạt động** | Chỉ hoạt động ở tầng Controller (Web Layer), bắt ngoại lệ từ các @RestController | Hoạt động ở bất kỳ tầng nào (Service, Repository, ...) miễn là bean được Spring quản lý |
| **Khả năng can thiệp đổi cấu trúc JSON trả về** | **CÓ** - Toàn quyền thay đổi HTTP Response: status code, body JSON, headers | **KHÔNG** - Không thể thay đổi response, chỉ quan sát ngoại lệ đã xảy ra, không can thiệp được luồng trả về |
| **Khả năng ghi Log ngầm** | Có thể ghi log nhưng không phải mục đích chính, sẽ làm "bẩn" tầng Web | **CÓ** - Rất phù hợp để ghi log ngầm ở tầng Service mà không ảnh hưởng business logic |
| **Có chặn/nuốt được ngoại lệ không?** | **CÓ** - Bắt ngoại lệ và trả về response tùy ý, ngoại lệ không lan ra ngoài | **KHÔNG** - Ngoại lệ vẫn tiếp tục ném lên sau khi advice thực thi xong |
| **Ảnh hưởng đến tầng Service** | Không ảnh hưởng, Service vẫn sạch | Không ảnh hưởng, Service vẫn sạch |
| **Thuộc module nào của Spring** | Spring MVC (Web) | Spring AOP (Core) |

## Lựa chọn công cụ

| Mục đích | Công cụ được chọn | Lý do |
|---|---|---|
| **Tạo HTTP Response JSON chuẩn cho Client** | `@RestControllerAdvice` + `@ExceptionHandler` | Có toàn quyền kiểm soát HTTP status, body JSON trả về. Che giấu StackTrace khỏi client |
| **Ghi Audit Log nội bộ để debug** | `@AfterThrowing` Aspect | Chạy ngầm ở tầng Service, ghi log chi tiết (tên method, tham số, exception message) ra file mà không làm rác code Service |

## Kiến trúc kết hợp

```
Client Request
    │
    ▼
┌──────────────────────────┐
│   Controller Layer       │
│                          │
│  @RestControllerAdvice   │◄── Bắt ngoại lệ → Trả JSON {status, message}
│  (GlobalExceptionHandler)│
└──────────┬───────────────┘
           │
           ▼
┌──────────────────────────┐
│   Service Layer          │
│                          │
│  @AfterThrowing Aspect   │◄── Ghi log ngầm khi có exception
│  (ExceptionLoggingAspect)│
│                          │
│  CourseService            │◄── throw ResourceNotFoundException
└──────────────────────────┘
```
