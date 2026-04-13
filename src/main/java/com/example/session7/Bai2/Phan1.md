bài 2 - phân tích tối ưu dropdown

1. vi phạm nguyên tắc gì

trong code, đoạn:

java
model.addAttribute("categories", categories);


bị lặp lại ở cả 3 method.

điều này vi phạm nguyên tắc **dry (don't repeat yourself)**
→ nghĩa là không nên lặp lại cùng một logic nhiều lần



2. rủi ro khi mở rộng

nếu sau này có 20 trang đều dùng danh sách này thì:

* phải sửa code ở nhiều nơi nếu dữ liệu thay đổi
* dễ quên sửa → gây lỗi không đồng nhất
* code dài, khó đọc, khó bảo trì

