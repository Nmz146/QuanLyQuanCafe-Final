# QUẢN LÝ QUÁN CÀ PHÊ

## Giới thiệu

Đây là đồ án môn **Phát triển phần mềm ứng dụng**.

Phần mềm được xây dựng bằng **Java Swing** kết hợp **SQL Server**, hỗ trợ quản lý hoạt động của quán cà phê.

## Chức năng

- Đăng nhập
- Quản lý sơ đồ bàn
- Bán hàng (POS)
- Đặt bàn trước
- Quản lý loại đồ uống
- Quản lý đồ uống
- Quản lý nhân viên
- Phân ca làm việc
- Quản lý hóa đơn
- Thống kê doanh thu
- Quản lý khách hàng
- Quản lý nguyên liệu
- Quản lý nhà cung cấp
- Quản lý phiếu nhập hàng
- Quản lý tài khoản
- Quản lý vai trò và phân quyền
- Nhật ký hoạt động

---

## Công nghệ sử dụng

- Java 17
- Java Swing
- SQL Server
- JDBC
- Maven

---

## Cấu hình cơ sở dữ liệu

SQL Server

```
Server: localhost
Database: QuanLyQuanCafe
Username: sa
Password: 12345678
```

---

## Tài khoản mặc định

### Quản trị viên

```
Tên đăng nhập: admin
Mật khẩu: 123456
```

### Nhân viên

```
Tên đăng nhập: nv01
Mật khẩu: 123456
```



## Hướng dẫn chạy

1. Restore hoặc Execute file SQL trong thư mục `database`.
2. Kiểm tra cấu hình kết nối SQL Server.
3. Mở project bằng IntelliJ IDEA.
4. Chạy file `Main.java`.



