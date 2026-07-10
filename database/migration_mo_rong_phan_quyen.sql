-- Migration: Mở rộng danh sách quyền chi tiết theo từng chức năng (xem/thêm/sửa/xóa/
-- thao tác đặc biệt riêng) + tạo vai trò mẫu thực tế. Idempotent - chạy lại nhiều lần
-- không lỗi, không phá dữ liệu vai_tro/quyen/vai_tro_quyen đã có từ
-- migration_phan_quyen_chi_tiet.sql (các mã quyền cũ như LOAI_DO_UONG_QUAN_LY,
-- KHO_NGUYEN_LIEU_XEM... vẫn còn nguyên trong bảng quyen, chỉ không còn được code Java
-- sử dụng nữa - không xóa để tránh mất lịch sử/tránh lỗi nếu có chỗ khác còn tham chiếu).
USE PTPMUD;
GO

-- 0. Đảm bảo các bảng nền tảng đã tồn tại (phòng trường hợp chạy trên DB chưa có migration trước).
IF COL_LENGTH('vai_tro', 'trang_thai') IS NULL
BEGIN
    ALTER TABLE vai_tro ADD trang_thai NVARCHAR(20) NOT NULL
        CONSTRAINT DF_vai_tro_trang_thai DEFAULT N'HoatDong'
        CHECK (trang_thai IN (N'HoatDong', N'NgungHoatDong'));
END
GO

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

-- 1. Danh sách quyền mở rộng - chỉ chèn mã quyền chưa tồn tại (an toàn khi chạy lại).
-- nhom_quyen được gom thành 9 nhóm để khớp đúng số tab hiển thị trong màn Vai trò/Phân quyền:
-- Bán hàng, Đồ uống (gồm cả Loại đồ uống), Bàn, Nhân sự (gồm cả Ca làm/Phân ca),
-- Khách hàng, Kho (gồm cả Nhà cung cấp/Phiếu nhập), Hóa đơn (gồm cả Lịch sử hóa đơn),
-- Thống kê, Hệ thống (gồm cả Tài khoản/Vai trò/Nhật ký).
INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT v.ma_quyen, v.ten_quyen, v.nhom_quyen, v.mo_ta
FROM (VALUES
    -- ===== Bán hàng / POS =====
    (N'POS_XEM',                    N'Xem sơ đồ bàn / POS',            N'Bán hàng', NULL),
    (N'POS_TAO_ORDER',              N'Tạo order',                       N'Bán hàng', NULL),
    (N'POS_THEM_MON',               N'Thêm món vào hóa đơn',            N'Bán hàng', NULL),
    (N'POS_XOA_MON',                N'Xóa món khỏi hóa đơn',            N'Bán hàng', NULL),
    (N'POS_THANH_TOAN',             N'Thanh toán hóa đơn',              N'Bán hàng', NULL),
    (N'POS_HUY_HOA_DON',            N'Hủy hóa đơn',                     N'Bán hàng', NULL),
    (N'POS_DAT_BAN',                N'Đặt bàn',                         N'Bán hàng', NULL),
    (N'POS_CHUYEN_BAN',             N'Chuyển bàn',                      N'Bán hàng', NULL),
    (N'POS_GIAM_GIA',               N'Áp dụng giảm giá',                N'Bán hàng', NULL),
    (N'POS_IN_HOA_DON',             N'In hóa đơn (tại POS)',            N'Bán hàng', NULL),

    -- ===== Đồ uống + Loại đồ uống =====
    (N'DO_UONG_XEM',                N'Xem menu đồ uống',                N'Đồ uống', NULL),
    (N'DO_UONG_THEM',               N'Thêm đồ uống',                    N'Đồ uống', NULL),
    (N'DO_UONG_SUA',                N'Sửa đồ uống',                     N'Đồ uống', NULL),
    (N'DO_UONG_XOA',                N'Xóa đồ uống',                     N'Đồ uống', NULL),
    (N'DO_UONG_TIM_KIEM',           N'Tìm kiếm đồ uống',                N'Đồ uống', NULL),
    (N'DO_UONG_DOI_TRANG_THAI',     N'Đổi trạng thái đồ uống',          N'Đồ uống', NULL),
    (N'LOAI_DO_UONG_XEM',           N'Xem loại đồ uống',                N'Đồ uống', NULL),
    (N'LOAI_DO_UONG_THEM',          N'Thêm loại đồ uống',               N'Đồ uống', NULL),
    (N'LOAI_DO_UONG_SUA',           N'Sửa loại đồ uống',                N'Đồ uống', NULL),
    (N'LOAI_DO_UONG_XOA',           N'Xóa loại đồ uống',                N'Đồ uống', NULL),

    -- ===== Bàn =====
    (N'BAN_XEM',                    N'Xem danh sách bàn',               N'Bàn', NULL),
    (N'BAN_THEM',                   N'Thêm bàn',                        N'Bàn', NULL),
    (N'BAN_SUA',                    N'Sửa bàn',                         N'Bàn', NULL),
    (N'BAN_XOA',                    N'Xóa bàn',                         N'Bàn', NULL),
    (N'BAN_CAP_NHAT_TRANG_THAI',    N'Cập nhật trạng thái bàn',         N'Bàn', NULL),
    (N'BAN_XEM_SO_DO',              N'Xem sơ đồ bàn',                   N'Bàn', NULL),

    -- ===== Nhân sự (Nhân viên + Ca làm + Phân ca) =====
    (N'NHAN_VIEN_XEM',              N'Xem nhân viên',                   N'Nhân sự', NULL),
    (N'NHAN_VIEN_THEM',             N'Thêm nhân viên',                  N'Nhân sự', NULL),
    (N'NHAN_VIEN_SUA',              N'Sửa nhân viên',                   N'Nhân sự', NULL),
    (N'NHAN_VIEN_XOA',              N'Xóa nhân viên',                   N'Nhân sự', NULL),
    (N'NHAN_VIEN_TIM_KIEM',         N'Tìm kiếm nhân viên',              N'Nhân sự', NULL),
    (N'CA_LAM_XEM',                 N'Xem danh mục ca làm',             N'Nhân sự', NULL),
    (N'CA_LAM_THEM',                N'Thêm ca làm',                     N'Nhân sự', NULL),
    (N'CA_LAM_SUA',                 N'Sửa ca làm',                      N'Nhân sự', NULL),
    (N'CA_LAM_XOA',                 N'Xóa ca làm',                      N'Nhân sự', NULL),
    (N'PHAN_CA_XEM',                N'Xem phân ca',                     N'Nhân sự', NULL),
    (N'PHAN_CA_THEM',               N'Phân ca cho nhân viên',           N'Nhân sự', NULL),
    (N'PHAN_CA_SUA',                N'Sửa phân ca',                     N'Nhân sự', NULL),
    (N'PHAN_CA_XOA',                N'Xóa phân ca',                     N'Nhân sự', NULL),

    -- ===== Khách hàng =====
    (N'KHACH_HANG_XEM',             N'Xem khách hàng',                  N'Khách hàng', NULL),
    (N'KHACH_HANG_THEM',            N'Thêm khách hàng',                 N'Khách hàng', NULL),
    (N'KHACH_HANG_SUA',             N'Sửa khách hàng',                  N'Khách hàng', NULL),
    (N'KHACH_HANG_XOA',             N'Xóa khách hàng',                  N'Khách hàng', NULL),
    (N'KHACH_HANG_TIM_KIEM',        N'Tìm kiếm khách hàng',             N'Khách hàng', NULL),

    -- ===== Kho (Nguyên liệu + Nhà cung cấp + Phiếu nhập) =====
    (N'NGUYEN_LIEU_XEM',            N'Xem nguyên liệu',                 N'Kho', NULL),
    (N'NGUYEN_LIEU_THEM',           N'Thêm nguyên liệu',                N'Kho', NULL),
    (N'NGUYEN_LIEU_SUA',            N'Sửa nguyên liệu',                 N'Kho', NULL),
    (N'NGUYEN_LIEU_XOA',            N'Xóa nguyên liệu',                 N'Kho', NULL),
    (N'NGUYEN_LIEU_CANH_BAO_TON_KHO', N'Xem cảnh báo tồn kho',          N'Kho', NULL),
    (N'NGUYEN_LIEU_KIEM_KHO',       N'Kiểm kho nguyên liệu',            N'Kho', NULL),
    (N'NHA_CUNG_CAP_XEM',           N'Xem nhà cung cấp',                N'Kho', NULL),
    (N'NHA_CUNG_CAP_THEM',          N'Thêm nhà cung cấp',               N'Kho', NULL),
    (N'NHA_CUNG_CAP_SUA',           N'Sửa nhà cung cấp',                N'Kho', NULL),
    (N'NHA_CUNG_CAP_XOA',           N'Xóa nhà cung cấp',                N'Kho', NULL),
    (N'PHIEU_NHAP_XEM',             N'Xem phiếu nhập',                  N'Kho', NULL),
    (N'PHIEU_NHAP_TAO',             N'Tạo phiếu nhập',                  N'Kho', NULL),
    (N'PHIEU_NHAP_SUA',             N'Sửa phiếu nhập',                  N'Kho', NULL),
    (N'PHIEU_NHAP_XOA',             N'Xóa phiếu nhập',                  N'Kho', NULL),
    (N'PHIEU_NHAP_XEM_CHI_TIET',    N'Xem chi tiết phiếu nhập',         N'Kho', NULL),
    (N'PHIEU_NHAP_DUYET',           N'Duyệt phiếu nhập',                N'Kho', NULL),

    -- ===== Hóa đơn + Lịch sử hóa đơn =====
    (N'HOA_DON_XEM',                N'Xem hóa đơn',                     N'Hóa đơn', NULL),
    (N'HOA_DON_XEM_CHI_TIET',       N'Xem chi tiết hóa đơn',            N'Hóa đơn', NULL),
    (N'HOA_DON_TIM_KIEM',           N'Tìm kiếm hóa đơn',                N'Hóa đơn', NULL),
    (N'HOA_DON_LOC_THEO_NGAY',      N'Lọc hóa đơn theo ngày',           N'Hóa đơn', NULL),
    (N'HOA_DON_HUY',                N'Hủy hóa đơn',                     N'Hóa đơn', NULL),
    (N'HOA_DON_IN',                 N'In hóa đơn',                      N'Hóa đơn', NULL),
    (N'LICH_SU_HOA_DON_XEM',        N'Xem lịch sử hóa đơn',             N'Hóa đơn', NULL),
    (N'LICH_SU_HOA_DON_XEM_CHI_TIET', N'Xem chi tiết lịch sử hóa đơn',  N'Hóa đơn', NULL),
    (N'LICH_SU_HOA_DON_TIM_KIEM',   N'Tìm kiếm lịch sử hóa đơn',        N'Hóa đơn', NULL),
    (N'LICH_SU_HOA_DON_LOC_THEO_NGAY', N'Lọc lịch sử hóa đơn theo ngày', N'Hóa đơn', NULL),

    -- ===== Thống kê =====
    (N'THONG_KE_XEM',                     N'Xem thống kê',                       N'Thống kê', NULL),
    (N'THONG_KE_DOANH_THU_TONG_QUAN',     N'Xem doanh thu tổng quan',            N'Thống kê', NULL),
    (N'THONG_KE_THEO_NGAY',               N'Xem thống kê theo ngày',             N'Thống kê', NULL),
    (N'THONG_KE_THEO_THANG',              N'Xem thống kê theo tháng',            N'Thống kê', NULL),
    (N'THONG_KE_THEO_NAM',                N'Xem thống kê theo năm',              N'Thống kê', NULL),
    (N'THONG_KE_THEO_KHOANG_NGAY',        N'Xem thống kê theo khoảng ngày',      N'Thống kê', NULL),
    (N'THONG_KE_DO_UONG_BAN_CHAY',        N'Xem đồ uống bán chạy',               N'Thống kê', NULL),
    (N'THONG_KE_DOANH_THU_THEO_DO_UONG',  N'Xem doanh thu theo đồ uống',         N'Thống kê', NULL),
    (N'THONG_KE_DOANH_THU_THEO_LOAI',     N'Xem doanh thu theo loại đồ uống',    N'Thống kê', NULL),
    (N'THONG_KE_XUAT_BAO_CAO',            N'Xuất báo cáo thống kê',              N'Thống kê', NULL),

    -- ===== Hệ thống (Tài khoản + Vai trò + Nhật ký + Hệ thống) =====
    (N'TAI_KHOAN_XEM',              N'Xem tài khoản',                   N'Hệ thống', NULL),
    (N'TAI_KHOAN_THEM',             N'Thêm tài khoản',                  N'Hệ thống', NULL),
    (N'TAI_KHOAN_SUA',              N'Sửa tài khoản',                   N'Hệ thống', NULL),
    (N'TAI_KHOAN_XOA',              N'Xóa tài khoản',                   N'Hệ thống', NULL),
    (N'TAI_KHOAN_DOI_MAT_KHAU',     N'Đổi mật khẩu tài khoản',          N'Hệ thống', NULL),
    (N'TAI_KHOAN_KHOA_MO',          N'Khóa/Mở khóa tài khoản',          N'Hệ thống', NULL),
    (N'VAI_TRO_XEM',                N'Xem vai trò',                     N'Hệ thống', NULL),
    (N'VAI_TRO_THEM',               N'Thêm vai trò',                    N'Hệ thống', NULL),
    (N'VAI_TRO_SUA',                N'Sửa vai trò',                     N'Hệ thống', NULL),
    (N'VAI_TRO_XOA',                N'Xóa vai trò',                     N'Hệ thống', NULL),
    (N'VAI_TRO_CAP_QUYEN',          N'Cấp quyền cho vai trò',           N'Hệ thống', NULL),
    (N'VAI_TRO_SAO_CHEP_QUYEN',     N'Sao chép quyền giữa các vai trò', N'Hệ thống', NULL),
    (N'NHAT_KY_XEM',                N'Xem nhật ký hoạt động',           N'Hệ thống', NULL),
    (N'NHAT_KY_TIM_KIEM',           N'Tìm kiếm nhật ký',                N'Hệ thống', NULL),
    (N'NHAT_KY_LOC_THEO_NGAY',      N'Lọc nhật ký theo ngày',           N'Hệ thống', NULL),
    (N'NHAT_KY_XOA',                N'Xóa nhật ký',                     N'Hệ thống', NULL),
    (N'HE_THONG_DOI_THEME',         N'Đổi theme/dark mode',             N'Hệ thống', NULL),
    (N'HE_THONG_DANG_XUAT',         N'Đăng xuất',                       N'Hệ thống', NULL),
    (N'HE_THONG_CAU_HINH',          N'Cấu hình hệ thống',               N'Hệ thống', NULL)
) AS v(ma_quyen, ten_quyen, nhom_quyen, mo_ta)
WHERE NOT EXISTS (SELECT 1 FROM quyen q WHERE q.ma_quyen = v.ma_quyen);
GO

-- 2. Gán TOÀN BỘ quyền (kể cả các mã cũ từ migration trước) cho vai trò Admin.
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

-- 3. Tạo 6 vai trò mẫu thực tế (chỉ chèn nếu tên vai trò chưa tồn tại).
INSERT INTO vai_tro (ten_vai_tro, mo_ta, trang_thai)
SELECT v.ten, v.mo_ta, N'HoatDong'
FROM (VALUES
    (N'Quản lý cửa hàng',    N'Quản lý toàn bộ hoạt động cửa hàng'),
    (N'Kế toán',             N'Theo dõi hóa đơn, doanh thu, báo cáo thống kê'),
    (N'Kiểm kho',            N'Quản lý nguyên liệu, nhà cung cấp, phiếu nhập'),
    (N'Nhân viên bán hàng',  N'Bán hàng tại quầy / POS'),
    (N'Phục vụ',             N'Order và phục vụ bàn'),
    (N'Pha chế',             N'Pha chế đồ uống, theo dõi menu')
) AS v(ten, mo_ta)
WHERE NOT EXISTS (SELECT 1 FROM vai_tro x WHERE x.ten_vai_tro = v.ten);
GO

-- 4. Gán quyền mẫu cho từng vai trò (chỉ chèn cặp vai_tro_id/quyen_id chưa có).

-- 4.1. Quản lý cửa hàng: gần như toàn quyền vận hành, trừ các thao tác hệ thống nhạy cảm nhất.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Quản lý cửa hàng'
  AND q.nhom_quyen IN (N'Bán hàng', N'Đồ uống', N'Bàn', N'Nhân sự', N'Khách hàng', N'Kho', N'Hóa đơn', N'Thống kê')
  AND q.ma_quyen NOT IN (N'POS_GIAM_GIA')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);

INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Quản lý cửa hàng'
  AND q.ma_quyen IN (N'TAI_KHOAN_XEM', N'TAI_KHOAN_THEM', N'TAI_KHOAN_SUA', N'TAI_KHOAN_KHOA_MO',
                     N'VAI_TRO_XEM', N'NHAT_KY_XEM', N'NHAT_KY_TIM_KIEM', N'NHAT_KY_LOC_THEO_NGAY',
                     N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- 4.2. Kế toán: hóa đơn, lịch sử hóa đơn, thống kê đầy đủ; chỉ xem khách hàng/kho.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Kế toán'
  AND (q.nhom_quyen = N'Thống kê'
       OR q.ma_quyen IN (N'HOA_DON_XEM', N'HOA_DON_XEM_CHI_TIET', N'HOA_DON_TIM_KIEM', N'HOA_DON_LOC_THEO_NGAY', N'HOA_DON_IN',
                         N'LICH_SU_HOA_DON_XEM', N'LICH_SU_HOA_DON_XEM_CHI_TIET', N'LICH_SU_HOA_DON_TIM_KIEM', N'LICH_SU_HOA_DON_LOC_THEO_NGAY',
                         N'KHACH_HANG_XEM', N'KHACH_HANG_TIM_KIEM',
                         N'NGUYEN_LIEU_XEM', N'NHA_CUNG_CAP_XEM', N'PHIEU_NHAP_XEM', N'PHIEU_NHAP_XEM_CHI_TIET',
                         N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT'))
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- 4.3. Kiểm kho: toàn quyền nguyên liệu/nhà cung cấp/phiếu nhập, không gì khác.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Kiểm kho'
  AND (q.nhom_quyen = N'Kho'
       OR q.ma_quyen IN (N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT'))
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- 4.4. Nhân viên bán hàng: POS đầy đủ (trừ hủy hóa đơn/giảm giá), xem đồ uống/bàn/khách hàng/hóa đơn.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Nhân viên bán hàng'
  AND q.ma_quyen IN (N'POS_XEM', N'POS_TAO_ORDER', N'POS_THEM_MON', N'POS_XOA_MON', N'POS_THANH_TOAN', N'POS_DAT_BAN',
                     N'DO_UONG_XEM', N'DO_UONG_TIM_KIEM',
                     N'BAN_XEM', N'BAN_XEM_SO_DO', N'BAN_CAP_NHAT_TRANG_THAI',
                     N'KHACH_HANG_XEM', N'KHACH_HANG_THEM', N'KHACH_HANG_TIM_KIEM',
                     N'HOA_DON_XEM', N'HOA_DON_XEM_CHI_TIET',
                     N'LICH_SU_HOA_DON_XEM', N'LICH_SU_HOA_DON_XEM_CHI_TIET', N'LICH_SU_HOA_DON_TIM_KIEM',
                     N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- 4.5. Phục vụ: order/phục vụ bàn, không thanh toán, không hủy hóa đơn.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Phục vụ'
  AND q.ma_quyen IN (N'POS_XEM', N'POS_TAO_ORDER', N'POS_THEM_MON', N'POS_DAT_BAN',
                     N'DO_UONG_XEM',
                     N'BAN_XEM', N'BAN_XEM_SO_DO', N'BAN_CAP_NHAT_TRANG_THAI',
                     N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- 4.6. Pha chế: xem menu/đổi trạng thái món, xem POS để biết order cần pha, cảnh báo tồn kho nguyên liệu.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Pha chế'
  AND q.ma_quyen IN (N'POS_XEM',
                     N'DO_UONG_XEM', N'DO_UONG_TIM_KIEM', N'DO_UONG_DOI_TRANG_THAI',
                     N'NGUYEN_LIEU_XEM', N'NGUYEN_LIEU_CANH_BAO_TON_KHO',
                     N'HE_THONG_DOI_THEME', N'HE_THONG_DANG_XUAT')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO
