# Luồng xử lý request trong hệ thống

Client gọi API

```text
Client
   |
   v
```

---

## Tầng Controller

- Nhận request HTTP từ client
- Gọi xuống Service
- Không xử lý nghiệp vụ
- Không dùng try-catch

```text
[CONTROLLER]
```

---

## Tầng AOP

AOP sẽ chạy trước khi vào Service.

Tại đây có thể:

- Kiểm tra số tiền âm
- Kiểm tra địa chỉ không hợp lệ
- Kiểm tra giao dịch lớn
- Ghi log request
- Ghi log exception

Ví dụ:

- Số tiền âm  
  → `InvalidAmountException`

- Ví quá ngắn  
  → `InvalidAddressException`

- Giao dịch lớn hơn 10000  
  → `HighRiskException`

```text
[AOP]
```

Nếu hợp lệ thì mới cho xuống Service.

---

## Tầng Service

- Chỉ xử lý nghiệp vụ chính
- Không có if phức tạp
- Không có try-catch
- Code gọn và dễ đọc

Ví dụ:

```java
transactionRepository.save(transaction);
```

```text
[SERVICE]
```

---

## Tầng Exception Handler

Nếu có exception xảy ra:

```text
@RestControllerAdvice
```

sẽ bắt toàn bộ lỗi.

Nhiệm vụ:

- Chuyển exception thành JSON
- Trả HTTP 400 hoặc 500
- Ẩn stack trace hệ thống

Ví dụ response:

```json
{
  "message": "Invalid amount"
}
```

```text
[EXCEPTION HANDLER]
```

---

## Kết quả cuối cùng

Client sẽ nhận:

- JSON thành công  
  hoặc
- JSON lỗi rõ ràng, dễ hiểu