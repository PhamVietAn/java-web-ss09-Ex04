
## Giải pháp 1: Dùng <input type="hidden">

### Cách hoạt động:
- Sau mỗi bước submit form
- Dữ liệu bước trước được gắn vào các thẻ:
  <input type="hidden">
- Khi submit → dữ liệu được gửi lại server

### Ưu điểm:
- Không tốn RAM server
- Dễ triển khai

### Nhược điểm:
- Người dùng có thể F12 → sửa dữ liệu
- Không an toàn (có thể bị gian lận)

---

## Giải pháp 2: Dùng @SessionAttributes

### Cách hoạt động:
- Dữ liệu được lưu trong Session trên server
- Các bước sau sẽ lấy lại dữ liệu từ Session

### Ưu điểm:
- Dữ liệu không nằm ở client → an toàn hơn
- Không bị sửa bằng F12

### Nhược điểm:
- Tốn RAM server
- Nếu không dọn dẹp → dễ gây tràn bộ nhớ

# So sánh 2 giải pháp

| Tiêu chí                | Hidden Input (Client) | Session (@SessionAttributes) |
|------------------------|----------------------|-------------------------------|
| Bảo mật                | Thấp (có thể F12 sửa)| Cao (lưu trên server)        |
| Độ phức tạp code       | Dễ                   | Trung bình                   |
| Tốn RAM server         | Không                | Có                           |
| Rủi ro tràn RAM        | Không                | Có (nếu không clear)         |

## Kết luận

→ Chọn: @SessionAttributes

Vì:
- Đảm bảo bảo mật dữ liệu
- Phù hợp với form nhiều bước
- Có thể xử lý vấn đề RAM bằng cách dọn session sau khi hoàn tất