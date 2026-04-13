# bài 1 - phân tích lỗi data binding

## 1. tại sao tên cửa hàng bị null

html:

```html id="l7l0tb"
<input type="text" name="restaurantName">
```

model:

```java id="y3x1nt"
private String name;
```

spring map dữ liệu dựa theo tên field, nhưng ở đây:

* html: restaurantName
* java: name

2 tên khác nhau nên spring không map được → name bị null

---

## 2. tại sao checkbox active bị lỗi

html:

```html id="p7r7qh"
<input type="checkbox" name="active" value="MỞ_CỬA">
```

model:

```java id="2xq9gi"
private boolean active;
```

có 2 vấn đề:

* nếu không tick checkbox → không gửi dữ liệu lên server
* value là "MỞ_CỬA" (string) → không ép sang boolean được

---

