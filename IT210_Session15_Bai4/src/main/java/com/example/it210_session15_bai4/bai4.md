# Phần A - Phân tích & Đề xuất

## 1. Input / Output

**Input:**

* categoryName (String)
* discountPercentage (double)

**Output:**

* Thành công: số lượng sản phẩm được cập nhật
* Thất bại:

    * % không hợp lệ → báo lỗi
    * Không có sản phẩm → thông báo phù hợp

---

## 2. Giải pháp

### Giải pháp 1: Load lên RAM + xử lý

* Dùng `findByCategoryAndStatus`
* Lấy toàn bộ danh sách sản phẩm
* Dùng vòng lặp tính lại giá
* Lưu bằng `saveAll()` hoặc Dirty Checking

---

### Giải pháp 2: Update trực tiếp DB (khuyến nghị)

* Dùng `@Modifying` + `@Query`
* Viết JPQL UPDATE:

    * Tính toán giá ngay trong query
* Thực thi 1 câu lệnh duy nhất xuống DB

---

## 3. Kết luận

* Có 2 hướng:

    * Xử lý trên Java (tốn RAM)
    * Xử lý trực tiếp DB (tối ưu hơn)
