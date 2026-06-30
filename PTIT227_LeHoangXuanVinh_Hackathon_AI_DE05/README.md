# PHẦN 1 – REFACTORING TRANSFERSERVICE

## Mục tiêu
- Tách tính phí bằng Strategy Pattern.
- Tách OTP và Core Banking khỏi nghiệp vụ chuyển tiền.
- Tuân thủ SOLID và Clean Code.

## Prompt 1
> Bạn là Senior Java Architect... Hãy phân tích các vi phạm SOLID và đề xuất hướng refactor.

### Tóm tắt phản hồi AI
- Vi phạm SRP.
- Vi phạm OCP.
- Đề xuất FeeStrategy, OTPService, CoreBankingSyncService.

## Prompt 2
> Refactor sử dụng Strategy Pattern, giữ nguyên nghiệp vụ.

### Kết quả
- FeeStrategy
- InternalFeeStrategy
- NapasFeeStrategy
- SwiftFeeStrategy
- FeeStrategyFactory

## Prompt 3
> Tiếp tục tách OTP và Core Banking khỏi TransferService.

### Kết quả
TransferService chỉ còn:
- validate
- tính phí
- trừ tiền
- tạo Transaction

OTP và Sync được chuyển sang service riêng.

---

# PHẦN 2 – DEBUGGING SECURITY (JAVA CORE)

## Bài toán
Ứng dụng trả HTTP 500 thay vì HTTP 403 khi người dùng không đủ quyền.

## Prompt 1
> Phân tích Root Cause, chưa sửa code.

### Phản hồi AI
- Exception không được xử lý tập trung.
- Filter làm sập luồng xử lý.

## Prompt 2
> Thiết kế lại bằng Java Core, không dùng Spring.

### Thiết kế
- Request
- Response
- AuthenticationFilter
- AuthorizationFilter
- SecurityPipeline
- ExceptionHandler

## Prompt 3
> Sinh mã nguồn Java Core hoàn chỉnh.

### Kết quả
- SecurityPipeline bắt AccessDeniedException.
- ExceptionHandler trả JSON:
```json
{"error":"FORBIDDEN","message":"Access Denied"}
```

### Vì sao không dùng try-catch trong Filter?
- Khó bảo trì.
- Lặp code.
- Không tập trung xử lý lỗi.

---

# PHẦN 3 – PHÂN TÍCH HỆ THỐNG

## Nhiệm vụ 1 – Tech Stack

### Prompt
> Đề xuất Tech Stack cho Rikkei Digital Bank.


### Lý do thuyết phục khách hàng lựa chọn Tech Stack
| Thành phần     | Công nghệ             | Lý do thuyết phục khách hàng                                                                                                                                                                                                                                             |
| -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Backend        | Java 17 + Spring Boot | Java là nền tảng ổn định, được nhiều ngân hàng và doanh nghiệp tài chính sử dụng. Phiên bản Java 17 là LTS, hiệu năng cao, được hỗ trợ lâu dài, phù hợp với hệ thống ngân hàng cần tính ổn định nhiều năm. Spring Boot giúp rút ngắn thời gian phát triển và dễ bảo trì. |
| Database       | PostgreSQL            | PostgreSQL tuân thủ đầy đủ ACID, rất phù hợp cho các giao dịch tài chính, đảm bảo dữ liệu không bị mất hoặc sai lệch khi chuyển tiền.                                                                                                                                    |
| Cache          | Redis                 | Redis lưu dữ liệu trên RAM nên tốc độ đọc/ghi rất nhanh. Thích hợp để lưu OTP, Session đăng nhập, hạn mức giao dịch trong ngày và giảm tải cho Database.                                                                                                                 |
| Message Broker | Apache Kafka          | Kafka xử lý hàng triệu sự kiện theo thời gian thực, rất phù hợp để phát hiện giao dịch gian lận (Fraud Detection), gửi thông báo và ghi lịch sử giao dịch mà không ảnh hưởng đến tốc độ xử lý chính.                                                                     |
| Authentication | Spring Security + JWT | JWT giúp xác thực người dùng mà không cần lưu Session trên Server, dễ mở rộng khi hệ thống có nhiều máy chủ và phù hợp với ứng dụng Mobile Banking.                                                                                                                      |
| Logging        | ELK Stack             | ELK tập trung toàn bộ log của hệ thống vào một nơi, giúp đội vận hành nhanh chóng phát hiện và xử lý lỗi, đồng thời đáp ứng yêu cầu kiểm toán trong lĩnh vực ngân hàng.                                                                                                  |
| Monitoring     | Prometheus + Grafana  | Theo dõi CPU, RAM, số lượng giao dịch, độ trễ API và cảnh báo khi hệ thống có dấu hiệu quá tải hoặc bất thường.                                                                                                                                                          |
| Container      | Docker                | Đóng gói ứng dụng thành container giúp triển khai nhanh, đồng nhất giữa môi trường phát triển, kiểm thử và sản xuất.                                                                                                                                                     |
| Orchestration  | Kubernetes            | Tự động mở rộng số lượng máy chủ khi lượng giao dịch tăng cao, đảm bảo hệ thống luôn hoạt động liên tục và có khả năng chịu lỗi tốt.                                                                                                                                     |


### Tóm tắt AI
- Java 17
- Spring Boot
- PostgreSQL
- Redis
- Kafka
- JWT
- Docker
- ELK
- Prometheus
- Grafana

### Nhận xét
Đồng ý vì đáp ứng ACID, realtime và khả năng mở rộng.

---

## Nhiệm vụ 2 – Entity Analysis

### Prompt
> Liệt kê các Entity.

### Danh sách
- User
- Role
- Account
- Transaction
- SavingAccount
- InterestRate
- TransferLimit
- FraudAlert
- Notification
- Branch
- Employee

---

## Nhiệm vụ 3 – ERD

### Prompt
> Sinh Mermaid ERD.

```mermaid
erDiagram
USER ||--o{ ACCOUNT : owns
ACCOUNT ||--o{ TRANSACTION : has
ACCOUNT ||--o{ SAVING_ACCOUNT : owns
USER ||--o{ FRAUD_ALERT : receives
USER ||--o{ NOTIFICATION : receives
```
# KẾT LUẬN

- Áp dụng Prompt Engineering.
- Refactor theo SOLID.
- Debug Security bằng Java Core.
- Phân tích kiến trúc hệ thống.
- Thiết kế Entity và ERD.
- Lưu lịch sử Prompt theo Iterative Prompting.
