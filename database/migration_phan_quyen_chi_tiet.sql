-- Migration: Phân quyền chi tiết theo vai trò (bảng quyen, vai_tro_quyen, cột trang_thai
-- cho vai_tro). Idempotent - chạy lại nhiều lần không lỗi, không phá vai_tro/tai_khoan
-- hiện có. Chạy 1 lần trên database PTPMUD đã tồn tại.
USE PTPMUD;
GO

-- 1. Bổ sung trạng thái hoạt động/ngừng hoạt động cho vai_tro (bảng cũ chưa có cột này).
IF COL_LENGTH('vai_tro', 'trang_thai') IS NULL
BEGIN
    ALTER TABLE vai_tro ADD trang_thai NVARCHAR(20) NOT NULL
        CONSTRAINT DF_vai_tro_trang_thai DEFAULT N'HoatDong'
        CHECK (trang_thai IN (N'HoatDong', N'NgungHoatDong'));
END
GO

-- 2. Danh mục quyền hạn.
IF OBJECT_ID('quyen', 'U') IS NULL
BEGIN
    CREATE TABLE quyen (
        quyen_id INT IDENTITY(1,1) PRIMARY KEY,
        ma_quyen NVARCHAR(50) NOT NULL UNIQUE,
        ten_quyen NVARCHAR(150) NOT NULL,
        nhom_quyen NVARCHAR(50) NOT NULL,
        mo_ta NVARCHAR(255)
    );
END
GO

-- 3. Gán quyền cho vai trò (nhiều-nhiều).
IF OBJECT_ID('vai_tro_quyen', 'U') IS NULL
BEGIN
    CREATE TABLE vai_tro_quyen (
        vai_tro_id INT NOT NULL,
        quyen_id INT NOT NULL,
        CONSTRAINT PK_vai_tro_quyen PRIMARY KEY (vai_tro_id, quyen_id),
        CONSTRAINT FK_vtq_vai_tro FOREIGN KEY (vai_tro_id) REFERENCES vai_tro(vai_tro_id) ON DELETE CASCADE,
        CONSTRAINT FK_vtq_quyen FOREIGN KEY (quyen_id) REFERENCES quyen(quyen_id) ON DELETE CASCADE
    );
END
GO

-- 4. Danh sách quyền mặc định - chỉ chèn mã quyền chưa tồn tại (an toàn khi chạy lại).
INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT v.ma_quyen, v.ten_quyen, v.nhom_quyen, v.mo_ta
FROM (VALUES
    (N'BAN_XEM',                    N'Xem sơ đồ bàn',                      N'Bàn',         NULL),
    (N'BAN_THEM',                   N'Thêm bàn',                           N'Bàn',         NULL),
    (N'BAN_SUA',                    N'Sửa bàn',                            N'Bàn',         NULL),
    (N'BAN_XOA',                    N'Xóa bàn',                            N'Bàn',         NULL),
    (N'BAN_DAT_TRUOC',              N'Đặt bàn',                            N'Bàn',         NULL),
    (N'BAN_CAP_NHAT_TRANG_THAI',    N'Cập nhật trạng thái bàn',            N'Bàn',         NULL),

    (N'POS_XEM',                    N'Xem sơ đồ bàn (bán hàng)',           N'Bán hàng',    NULL),
    (N'POS_ORDER',                  N'Tạo hóa đơn / order, thêm món',      N'Bán hàng',    NULL),
    (N'POS_XOA_MON',                N'Xóa món khỏi hóa đơn',               N'Bán hàng',    NULL),
    (N'POS_THANH_TOAN',             N'Thanh toán hóa đơn',                 N'Bán hàng',    NULL),
    (N'POS_HUY_HOA_DON',            N'Hủy hóa đơn',                       N'Bán hàng',    NULL),

    (N'DO_UONG_XEM',                N'Xem menu đồ uống',                   N'Menu',        NULL),
    (N'DO_UONG_THEM',               N'Thêm đồ uống',                       N'Menu',        NULL),
    (N'DO_UONG_SUA',                N'Sửa đồ uống',                        N'Menu',        NULL),
    (N'DO_UONG_XOA',                N'Xóa đồ uống',                        N'Menu',        NULL),
    (N'LOAI_DO_UONG_QUAN_LY',       N'Quản lý loại đồ uống',               N'Menu',        NULL),

    (N'NHAN_VIEN_XEM',              N'Xem nhân viên',                      N'Nhân sự',     NULL),
    (N'NHAN_VIEN_THEM',             N'Thêm nhân viên',                     N'Nhân sự',     NULL),
    (N'NHAN_VIEN_SUA',              N'Sửa nhân viên',                      N'Nhân sự',     NULL),
    (N'NHAN_VIEN_XOA',              N'Xóa nhân viên',                      N'Nhân sự',     NULL),
    (N'CA_LAM_QUAN_LY',             N'Quản lý ca làm',                     N'Nhân sự',     NULL),
    (N'PHAN_CA_QUAN_LY',            N'Phân ca làm việc',                   N'Nhân sự',     NULL),

    (N'KHO_NGUYEN_LIEU_XEM',        N'Xem nguyên liệu',                    N'Kho',         NULL),
    (N'KHO_NGUYEN_LIEU_THEM',       N'Thêm nguyên liệu',                   N'Kho',         NULL),
    (N'KHO_NGUYEN_LIEU_SUA',        N'Sửa nguyên liệu',                    N'Kho',         NULL),
    (N'KHO_NGUYEN_LIEU_XOA',        N'Xóa nguyên liệu',                    N'Kho',         NULL),
    (N'KHO_NHA_CUNG_CAP_XEM',       N'Xem nhà cung cấp',                   N'Kho',         NULL),
    (N'KHO_NHA_CUNG_CAP_QUAN_LY',   N'Quản lý nhà cung cấp',               N'Kho',         NULL),
    (N'KHO_PHIEU_NHAP_XEM',         N'Xem phiếu nhập',                     N'Kho',         NULL),
    (N'KHO_PHIEU_NHAP_TAO',         N'Tạo phiếu nhập',                     N'Kho',         NULL),
    (N'KHO_PHIEU_NHAP_XOA',         N'Xóa phiếu nhập',                     N'Kho',         NULL),

    (N'KHACH_HANG_XEM',             N'Xem khách hàng',                     N'Khách hàng',  NULL),
    (N'KHACH_HANG_THEM',            N'Thêm khách hàng',                    N'Khách hàng',  NULL),
    (N'KHACH_HANG_SUA',             N'Sửa khách hàng',                     N'Khách hàng',  NULL),
    (N'KHACH_HANG_XOA',             N'Xóa khách hàng',                     N'Khách hàng',  NULL),

    (N'HOA_DON_XEM',                N'Xem hóa đơn',                        N'Hóa đơn',     NULL),
    (N'HOA_DON_LICH_SU_XEM',        N'Xem lịch sử hóa đơn',                N'Hóa đơn',     NULL),
    (N'HOA_DON_CHI_TIET_XEM',       N'Xem chi tiết hóa đơn',               N'Hóa đơn',     NULL),
    (N'HOA_DON_IN',                 N'In hóa đơn',                         N'Hóa đơn',     NULL),

    (N'THONG_KE_XEM',               N'Xem thống kê doanh thu',             N'Thống kê',    NULL),
    (N'THONG_KE_DOANH_THU',         N'Xem doanh thu theo ngày/tháng/năm',  N'Thống kê',    NULL),
    (N'THONG_KE_DO_UONG',           N'Xem doanh thu theo món',             N'Thống kê',    NULL),
    (N'THONG_KE_LOAI_DO_UONG',      N'Xem doanh thu theo loại đồ uống',    N'Thống kê',    NULL),

    (N'TAI_KHOAN_QUAN_LY',          N'Quản lý tài khoản',                  N'Hệ thống',    NULL),
    (N'VAI_TRO_QUAN_LY',            N'Quản lý vai trò',                    N'Hệ thống',    NULL),
    (N'NHAT_KY_XEM',                N'Xem nhật ký hoạt động',              N'Hệ thống',    NULL),
    (N'NHAT_KY_XOA',                N'Xóa nhật ký',                        N'Hệ thống',    NULL),
    (N'GIAO_DIEN_DOI_THEME',        N'Đổi theme/dark mode',                N'Hệ thống',    NULL)
) AS v(ma_quyen, ten_quyen, nhom_quyen, mo_ta)
WHERE NOT EXISTS (SELECT 1 FROM quyen q WHERE q.ma_quyen = v.ma_quyen);
GO

-- 5. Gán TOÀN BỘ quyền cho vai trò Admin.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt
CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Admin'
  AND NOT EXISTS (
      SELECT 1 FROM vai_tro_quyen vtq
      WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id
  );
GO

-- 6. Gán quyền mặc định phù hợp cho vai trò NhanVien (nhân viên bán hàng tại quầy):
--    xem/order/thanh toán tại POS, xem menu/bàn/khách hàng/hóa đơn. KHÔNG có quyền
--    quản trị (nhân viên, tài khoản, vai trò, kho, thống kê, nhật ký...).
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt
CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'NhanVien'
  AND q.ma_quyen IN (
      N'BAN_XEM', N'BAN_DAT_TRUOC', N'BAN_CAP_NHAT_TRANG_THAI',
      N'POS_XEM', N'POS_ORDER', N'POS_XOA_MON', N'POS_THANH_TOAN',
      N'DO_UONG_XEM',
      N'KHACH_HANG_XEM',
      N'HOA_DON_LICH_SU_XEM', N'HOA_DON_CHI_TIET_XEM'
  )
  AND NOT EXISTS (
      SELECT 1 FROM vai_tro_quyen vtq
      WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id
  );
GO
