IF DB_ID('PTPMUD') IS NULL
    CREATE DATABASE PTPMUD;
GO

USE PTPMUD;
GO
CREATE TABLE nhan_vien (
    nhan_vien_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_nv NVARCHAR(20) NOT NULL UNIQUE,
    ho_ten NVARCHAR(100) NOT NULL,
    gioi_tinh NVARCHAR(10) DEFAULT N'Khac' CHECK (gioi_tinh IN (N'Nam', N'Nu', N'Khac')),
    ngay_sinh DATE,
    so_dien_thoai NVARCHAR(15),
    email NVARCHAR(100),
    dia_chi NVARCHAR(255),
    chuc_vu NVARCHAR(50),
    ngay_vao_lam DATE,
    trang_thai NVARCHAR(20) DEFAULT N'DangLam' CHECK (trang_thai IN (N'DangLam', N'NghiViec'))
);
CREATE TABLE vai_tro (
    vai_tro_id INT IDENTITY(1,1) PRIMARY KEY,
    ten_vai_tro NVARCHAR(50) NOT NULL UNIQUE,
    mo_ta NVARCHAR(255),
);
CREATE TABLE tai_khoan (
    tai_khoan_id INT IDENTITY(1,1) PRIMARY KEY,
    ten_dang_nhap NVARCHAR(50) NOT NULL UNIQUE,
    mat_khau_hash NVARCHAR(255) NOT NULL,
    nhan_vien_id INT NOT NULL,
    vai_tro_id INT NOT NULL,
    trang_thai NVARCHAR(20) DEFAULT N'HoatDong' CHECK (trang_thai IN (N'HoatDong', N'Khoa')),
    lan_dang_nhap_cuoi DATETIME NULL,
    CONSTRAINT FK_tai_khoan_nhan_vien FOREIGN KEY (nhan_vien_id) REFERENCES nhan_vien(nhan_vien_id),
    CONSTRAINT FK_tai_khoan_vai_tro FOREIGN KEY (vai_tro_id) REFERENCES vai_tro(vai_tro_id)
);
CREATE TABLE loai_do_uong (
    loai_id INT IDENTITY(1,1) PRIMARY KEY,
    ten_loai NVARCHAR(100) NOT NULL UNIQUE,
);
CREATE TABLE do_uong (
    do_uong_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_mon NVARCHAR(20) NOT NULL UNIQUE,
    ten_mon NVARCHAR(100) NOT NULL,
    loai_id INT NOT NULL,
    don_gia DECIMAL(12,2) NOT NULL,
    don_vi_tinh NVARCHAR(30) DEFAULT N'Ly',
    mo_ta NVARCHAR(255),
    trang_thai NVARCHAR(20) DEFAULT N'ConBan'
        CHECK (trang_thai IN (N'ConBan', N'NgungBan')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_do_uong_loai FOREIGN KEY (loai_id)
        REFERENCES loai_do_uong(loai_id)
);
GO

CREATE INDEX idx_do_uong_ten_mon ON do_uong(ten_mon);
CREATE INDEX idx_do_uong_loai ON do_uong(loai_id);

CREATE TABLE ban_cafe (
    ban_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_ban NVARCHAR(20) NOT NULL UNIQUE,
    ten_ban NVARCHAR(50) NOT NULL,
    khu_vuc NVARCHAR(50),
    suc_chua INT DEFAULT 4,
    trang_thai NVARCHAR(20) DEFAULT N'Trong'
        CHECK (trang_thai IN (N'Trong', N'DangSuDung', N'DaDatTruoc')),
);

CREATE TABLE hoa_don (
    hoa_don_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_hoa_don NVARCHAR(30) NOT NULL UNIQUE,
    ban_id INT NULL,
    tai_khoan_id INT NOT NULL,
    loai_hoa_don NVARCHAR(20) DEFAULT N'TaiQuan'
        CHECK (loai_hoa_don IN (N'TaiQuan', N'MangDi', N'GiaoHang', N'DatTruoc')),
    thoi_gian_mo DATETIME DEFAULT GETDATE(),
    thoi_gian_thanh_toan DATETIME NULL,
    trang_thai NVARCHAR(20) DEFAULT N'DangPhucVu'
        CHECK (trang_thai IN (N'DangPhucVu', N'DaThanhToan', N'DaHuy')),
    tong_tien DECIMAL(12,2) DEFAULT 0,
    CONSTRAINT FK_hoa_don_ban FOREIGN KEY (ban_id)
        REFERENCES ban_cafe(ban_id),
    CONSTRAINT FK_hoa_don_tai_khoan FOREIGN KEY (tai_khoan_id)
        REFERENCES tai_khoan(tai_khoan_id)
);
GO

CREATE INDEX idx_hoa_don_ban ON hoa_don(ban_id);
CREATE INDEX idx_hoa_don_trang_thai ON hoa_don(trang_thai);
CREATE INDEX idx_hoa_don_thoi_gian_mo ON hoa_don(thoi_gian_mo);

CREATE TABLE chi_tiet_hoa_don (
    chi_tiet_id INT IDENTITY(1,1) PRIMARY KEY,
    hoa_don_id INT NOT NULL,
    do_uong_id INT NOT NULL,
    so_luong INT NOT NULL,
    don_gia DECIMAL(12,2) NOT NULL,
    thanh_tien DECIMAL(12,2) NOT NULL,
    CONSTRAINT FK_cthd_hoa_don FOREIGN KEY (hoa_don_id)
        REFERENCES hoa_don(hoa_don_id) ON DELETE CASCADE,
    CONSTRAINT FK_cthd_do_uong FOREIGN KEY (do_uong_id)
        REFERENCES do_uong(do_uong_id)
);
GO

CREATE INDEX idx_cthd_hoa_don ON chi_tiet_hoa_don(hoa_don_id);
CREATE INDEX idx_cthd_do_uong ON chi_tiet_hoa_don(do_uong_id);

CREATE TABLE nguyen_lieu (
    nguyen_lieu_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_nguyen_lieu NVARCHAR(20) NOT NULL UNIQUE,
    ten_nguyen_lieu NVARCHAR(100) NOT NULL,
    don_vi_tinh NVARCHAR(30) NOT NULL,
    so_luong_ton DECIMAL(12,2) DEFAULT 0,
    muc_canh_bao DECIMAL(12,2) DEFAULT 0,
    gia_nhap_gan_nhat DECIMAL(12,2) DEFAULT 0,
    trang_thai NVARCHAR(20) DEFAULT N'ConHang'
        CHECK (trang_thai IN (N'ConHang', N'SapHet', N'HetHang'))
);
GO

CREATE INDEX idx_nguyen_lieu_ten ON nguyen_lieu(ten_nguyen_lieu);

CREATE TABLE nha_cung_cap (
    nha_cung_cap_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_ncc NVARCHAR(20) NOT NULL UNIQUE,
    ten_ncc NVARCHAR(100) NOT NULL,
    so_dien_thoai NVARCHAR(15),
    email NVARCHAR(100),
    dia_chi NVARCHAR(255),
);

CREATE TABLE phieu_nhap (
    phieu_nhap_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_phieu_nhap NVARCHAR(30) NOT NULL UNIQUE,
    nha_cung_cap_id INT NOT NULL,
    nhan_vien_id INT NOT NULL,
    ngay_nhap DATETIME DEFAULT GETDATE(),
    tong_tien DECIMAL(12,2) DEFAULT 0,
    CONSTRAINT FK_phieu_nhap_ncc FOREIGN KEY (nha_cung_cap_id)
        REFERENCES nha_cung_cap(nha_cung_cap_id),
    CONSTRAINT FK_phieu_nhap_nhan_vien FOREIGN KEY (nhan_vien_id)
        REFERENCES nhan_vien(nhan_vien_id)
);

CREATE TABLE chi_tiet_phieu_nhap (
    chi_tiet_phieu_nhap_id INT IDENTITY(1,1) PRIMARY KEY,
    phieu_nhap_id INT NOT NULL,
    nguyen_lieu_id INT NOT NULL,
    so_luong DECIMAL(12,2) NOT NULL,
    don_gia DECIMAL(12,2) NOT NULL,
    thanh_tien DECIMAL(12,2) NOT NULL,
    CONSTRAINT FK_ctpn_phieu_nhap FOREIGN KEY (phieu_nhap_id)
        REFERENCES phieu_nhap(phieu_nhap_id) ON DELETE CASCADE,
    CONSTRAINT FK_ctpn_nguyen_lieu FOREIGN KEY (nguyen_lieu_id)
        REFERENCES nguyen_lieu(nguyen_lieu_id)
);

CREATE TABLE nhat_ky_hoat_dong (
    nhat_ky_id INT IDENTITY(1,1) PRIMARY KEY,
    tai_khoan_id INT,
    hanh_dong NVARCHAR(100) NOT NULL,
    doi_tuong NVARCHAR(100),
    doi_tuong_id INT,
    noi_dung NVARCHAR(MAX),
    thoi_gian DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_nhat_ky_tai_khoan FOREIGN KEY (tai_khoan_id)
        REFERENCES tai_khoan(tai_khoan_id)
);
GO

CREATE INDEX idx_nhat_ky_thoi_gian ON nhat_ky_hoat_dong(thoi_gian);



CREATE TABLE khach_hang (
    khach_hang_id INT IDENTITY(1,1) PRIMARY KEY,
    ma_khach_hang NVARCHAR(20) NOT NULL UNIQUE,
    ho_ten NVARCHAR(100) NOT NULL,
    so_dien_thoai NVARCHAR(15),
    email NVARCHAR(100),
    dia_chi NVARCHAR(255),
    ngay_dang_ky DATETIME DEFAULT GETDATE(),
    trang_thai NVARCHAR(20) DEFAULT N'HoatDong'
        CHECK (trang_thai IN (N'HoatDong', N'NgungHoatDong')),
    ghi_chu NVARCHAR(255)
);


-- 1. Nhân viên
INSERT INTO nhan_vien 
(ma_nv, ho_ten, gioi_tinh, ngay_sinh, so_dien_thoai, email, dia_chi, chuc_vu, ngay_vao_lam, trang_thai)
VALUES
(N'NV001', N'Nguyễn Văn An', N'Nam', '2000-05-10', N'0901111222', N'an@gmail.com', N'Hà Nội', N'Quản lý', '2024-01-01', N'DangLam'),
(N'NV002', N'Trần Thị Bình', N'Nu', '2002-08-15', N'0903333444', N'binh@gmail.com', N'Hà Nội', N'Nhân viên', '2024-02-01', N'DangLam');

-- 2. Vai trò
INSERT INTO vai_tro 
(ten_vai_tro, mo_ta)
VALUES
(N'Admin', N'Quản trị toàn bộ hệ thống'),
(N'NhanVien', N'Nhân viên bán hàng');

-- 3. Tài khoản
INSERT INTO tai_khoan 
(ten_dang_nhap, mat_khau_hash, nhan_vien_id, vai_tro_id, trang_thai)
VALUES
(N'admin', N'123456', 1, 1, N'HoatDong'),
(N'nv01', N'123456', 2, 2, N'HoatDong');

-- 4. Loại đồ uống
INSERT INTO loai_do_uong 
(ten_loai)
VALUES
(N'Cà phê'),
(N'Trà sữa');

-- 5. Đồ uống
INSERT INTO do_uong 
(ma_mon, ten_mon, loai_id, don_gia, don_vi_tinh, mo_ta, trang_thai)
VALUES
(N'DU001', N'Cà phê sữa', 1, 25000, N'Ly', N'Cà phê sữa đá', N'ConBan'),
(N'DU002', N'Trà sữa trân châu', 2, 30000, N'Ly', N'Trà sữa truyền thống', N'ConBan');

-- 6. Bàn cafe
INSERT INTO ban_cafe 
(ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai)
VALUES
(N'B001', N'Bàn 1', N'Tầng 1', 4, N'Trong'),
(N'B002', N'Bàn 2', N'Tầng 1', 4, N'Trong');

-- 7. Hóa đơn
INSERT INTO hoa_don 
(ma_hoa_don, ban_id, tai_khoan_id, loai_hoa_don, thoi_gian_mo, thoi_gian_thanh_toan, trang_thai, tong_tien)
VALUES
(N'HD001', 1, 1, N'TaiQuan', GETDATE(), GETDATE(), N'DaThanhToan', 50000),
(N'HD002', 2, 2, N'TaiQuan', GETDATE(), NULL, N'DangPhucVu', 30000);

-- 8. Chi tiết hóa đơn
INSERT INTO chi_tiet_hoa_don 
(hoa_don_id, do_uong_id, so_luong, don_gia, thanh_tien)
VALUES
(1, 1, 2, 25000, 50000),
(2, 2, 1, 30000, 30000);

-- 9. Nguyên liệu
INSERT INTO nguyen_lieu 
(ma_nguyen_lieu, ten_nguyen_lieu, don_vi_tinh, so_luong_ton, muc_canh_bao, gia_nhap_gan_nhat, trang_thai)
VALUES
(N'NL001', N'Cà phê bột', N'Kg', 10, 2, 120000, N'ConHang'),
(N'NL002', N'Sữa đặc', N'Hộp', 20, 5, 25000, N'ConHang');

-- 10. Nhà cung cấp
INSERT INTO nha_cung_cap 
(ma_ncc, ten_ncc, so_dien_thoai, email, dia_chi)
VALUES
(N'NCC001', N'Công ty Cà phê Việt', N'0911111111', N'capheviet@gmail.com', N'Hà Nội'),
(N'NCC002', N'Công ty Sữa Ngon', N'0922222222', N'suangon@gmail.com', N'Hồ Chí Minh');

-- 11. Phiếu nhập
INSERT INTO phieu_nhap 
(ma_phieu_nhap, nha_cung_cap_id, nhan_vien_id, ngay_nhap, tong_tien)
VALUES
(N'PN001', 1, 1, GETDATE(), 1200000),
(N'PN002', 2, 2, GETDATE(), 500000);

-- 12. Chi tiết phiếu nhập
INSERT INTO chi_tiet_phieu_nhap 
(phieu_nhap_id, nguyen_lieu_id, so_luong, don_gia, thanh_tien)
VALUES
(1, 1, 10, 120000, 1200000),
(2, 2, 20, 25000, 500000);

-- 13. Nhật ký hoạt động
INSERT INTO nhat_ky_hoat_dong 
(tai_khoan_id, hanh_dong, doi_tuong, doi_tuong_id, noi_dung, thoi_gian)
VALUES
(1, N'Đăng nhập', N'tai_khoan', 1, N'Admin đăng nhập hệ thống', GETDATE()),
(2, N'Tạo hóa đơn', N'hoa_don', 2, N'Nhân viên tạo hóa đơn HD002', GETDATE());

--14. khach_hang
INSERT INTO khach_hang
(ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, trang_thai, ghi_chu)
VALUES
(N'KH001', N'Nguyễn Văn Minh', N'0981111222', N'minh@gmail.com', N'Hà Nội', N'HoatDong', N'Khách hàng thân thiết'),
(N'KH002', N'Trần Thị Lan', N'0983333444', N'lan@gmail.com', N'Hà Đông', N'HoatDong', N'Khách hàng mới');

USE PTPMUD;
GO



