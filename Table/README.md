# Restaurant Reservation Backend

## Giới thiệu

Dự án này xây dựng hệ thống backend giúp nhân viên nhà hàng thực hiện quy trình đặt bàn cho khách hàng một cách nhanh chóng và chính xác. Hệ thống hỗ trợ tìm bàn trống, nhập thông tin khách hàng, xác nhận thông tin đặt bàn và lưu dữ liệu vào cơ sở dữ liệu.

---

## Chức năng chính

### 1. Nhân viên chọn chức năng đặt bàn

Nhân viên thao tác trên giao diện để bắt đầu quy trình đặt bàn khi nhận cuộc gọi từ khách hàng.

### 2. Tìm bàn trống

* Nhân viên nhập **ngày**, **giờ bắt đầu**, **giờ kết thúc**.
* Hệ thống xử lý và trả về danh sách các bàn còn trống tương ứng, bao gồm:

  * Mã bàn
  * Tên bàn
  * Số lượng khách tối đa
  * Mô tả

### 3. Chọn bàn

Nhân viên chọn các bàn phù hợp với yêu cầu số lượng khách của khách hàng.

### 4. Nhập và tìm thông tin khách hàng

* Nhân viên nhập các thông tin khách hàng: **mã**, **tên**, **số điện thoại**, **email**, **địa chỉ**.
* Hệ thống hiển thị danh sách khách hàng trùng tên (nếu có), mỗi người trên một dòng kèm đầy đủ thông tin.
* Nhân viên chọn đúng khách hàng hoặc thêm mới nếu chưa tồn tại.

### 5. Xác nhận thông tin đặt bàn

Hệ thống hiển thị giao diện tổng hợp gồm:

* Thông tin bàn
* Thông tin khách hàng
* Ngày giờ đặt

Nhân viên xác nhận với khách và nhấn **Xác nhận** để lưu dữ liệu vào cơ sở dữ liệu.

---

## Công nghệ sử dụng

(Điền theo dự án của bạn, ví dụ:)

* **Ngôn ngữ**: Java    
* **Framework**: Spring Boot 
* **Cơ sở dữ liệu**: MySQL 
* **ORM**: Hibernate



## Ghi chú

Bạn có thể mở rộng hệ thống bằng các chức năng:

* Gửi email/SMS xác nhận đặt bàn
* Quản lý trạng thái bàn theo thời gian thực
* Tự động gợi ý bàn phù hợp

---

## Tác giả

Nguyễn Trọng Toàn

