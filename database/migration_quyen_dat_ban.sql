-- Migration: Quyền cho chức năng Đặt bàn trước. Phụ thuộc bảng quyen/vai_tro_quyen đã
-- được tạo bởi migration_mo_rong_phan_quyen.sql. Idempotent - chạy lại nhiều lần không lỗi.
USE PTPMUD;
GO

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT v.ma_quyen, v.ten_quyen, v.nhom_quyen, v.mo_ta
FROM (VALUES
    (N'DAT_BAN_XEM',      N'Xem đặt bàn trước',      N'Bàn', NULL),
    (N'DAT_BAN_TAO',      N'Tạo đặt bàn trước',      N'Bàn', NULL),
    (N'DAT_BAN_HUY',      N'Hủy đặt bàn trước',      N'Bàn', NULL),
    (N'DAT_BAN_NHAN_BAN', N'Nhận bàn đã đặt trước',  N'Bàn', NULL)
) AS v(ma_quyen, ten_quyen, nhom_quyen, mo_ta)
WHERE NOT EXISTS (SELECT 1 FROM quyen q WHERE q.ma_quyen = v.ma_quyen);
GO

-- Admin luôn có mọi quyền qua Session.laAdmin(), nhưng vẫn chèn bản ghi vai_tro_quyen để
-- hiển thị đúng và nhất quán trên màn Vai trò/Phân quyền.
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro = N'Admin'
  AND q.ma_quyen IN (N'DAT_BAN_XEM', N'DAT_BAN_TAO', N'DAT_BAN_HUY', N'DAT_BAN_NHAN_BAN')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO

-- Cấp cho các vai trò mẫu đã có quyền thao tác bàn/POS tương tự (xem migration_mo_rong_phan_quyen.sql).
INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id)
SELECT vt.vai_tro_id, q.quyen_id
FROM vai_tro vt CROSS JOIN quyen q
WHERE vt.ten_vai_tro IN (N'Quản lý cửa hàng', N'Nhân viên bán hàng', N'Phục vụ')
  AND q.ma_quyen IN (N'DAT_BAN_XEM', N'DAT_BAN_TAO', N'DAT_BAN_HUY', N'DAT_BAN_NHAN_BAN')
  AND NOT EXISTS (SELECT 1 FROM vai_tro_quyen vtq WHERE vtq.vai_tro_id = vt.vai_tro_id AND vtq.quyen_id = q.quyen_id);
GO
