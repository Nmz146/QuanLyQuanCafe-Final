USE PTPMUD;
GO

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'BAN_THEM', N'Thêm bàn', N'Bàn', N'Thêm bàn mới'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'BAN_THEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'BAN_SUA', N'Sửa bàn', N'Bàn', N'Cập nhật thông tin bàn'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'BAN_SUA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'BAN_XOA', N'Xóa bàn', N'Bàn', N'Xóa bàn'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'BAN_XOA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'POS_THEM_MON', N'Thêm món vào hóa đơn', N'Bán hàng', N'Thêm món khi order'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'POS_THEM_MON');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'POS_XOA_MON', N'Xóa món khỏi hóa đơn', N'Bán hàng', N'Xóa món khỏi order'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'POS_XOA_MON');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'POS_THANH_TOAN', N'Thanh toán hóa đơn', N'Bán hàng', N'Thanh toán hóa đơn'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'POS_THANH_TOAN');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'DO_UONG_XEM', N'Xem đồ uống', N'Menu', N'Xem danh sách đồ uống'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'DO_UONG_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'DO_UONG_THEM', N'Thêm đồ uống', N'Menu', N'Thêm món đồ uống'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'DO_UONG_THEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'DO_UONG_SUA', N'Sửa đồ uống', N'Menu', N'Sửa món đồ uống'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'DO_UONG_SUA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'DO_UONG_XOA', N'Xóa đồ uống', N'Menu', N'Xóa món đồ uống'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'DO_UONG_XOA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NGUYEN_LIEU_XEM', N'Xem nguyên liệu', N'Kho', N'Xem danh sách nguyên liệu'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NGUYEN_LIEU_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NGUYEN_LIEU_THEM', N'Thêm nguyên liệu', N'Kho', N'Thêm nguyên liệu'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NGUYEN_LIEU_THEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NGUYEN_LIEU_SUA', N'Sửa nguyên liệu', N'Kho', N'Sửa nguyên liệu'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NGUYEN_LIEU_SUA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NGUYEN_LIEU_XOA', N'Xóa nguyên liệu', N'Kho', N'Xóa nguyên liệu'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NGUYEN_LIEU_XOA');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NHA_CUNG_CAP_QUAN_LY', N'Quản lý nhà cung cấp', N'Kho', N'Thêm/sửa/xóa nhà cung cấp'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NHA_CUNG_CAP_QUAN_LY');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'PHIEU_NHAP_TAO', N'Tạo phiếu nhập', N'Kho', N'Tạo phiếu nhập hàng'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'PHIEU_NHAP_TAO');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NHAN_VIEN_XEM', N'Xem nhân viên', N'Nhân sự', N'Xem danh sách nhân viên'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NHAN_VIEN_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'NHAN_VIEN_THEM', N'Thêm nhân viên', N'Nhân sự', N'Thêm nhân viên'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'NHAN_VIEN_THEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'THONG_KE_XEM', N'Xem thống kê', N'Thống kê', N'Xem thống kê doanh thu'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'THONG_KE_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'TAI_KHOAN_QUAN_LY', N'Quản lý tài khoản', N'Hệ thống', N'Quản lý tài khoản'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'TAI_KHOAN_QUAN_LY');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'VAI_TRO_CAP_QUYEN', N'Cấp quyền vai trò', N'Hệ thống', N'Cấp quyền cho vai trò'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'VAI_TRO_CAP_QUYEN');
GO

-- Cấp toàn bộ quyền cho Admin
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt
CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Admin'
AND NOT EXISTS (
    SELECT 1
    FROM vai_tro_quyen vtq
    WHERE vtq.vai_tro_id = vt.vai_tro_id
      AND vtq.quyen_id = q.quyen_id
);
GO

USE PTPMUD;
GO

SELECT * FROM quyen;