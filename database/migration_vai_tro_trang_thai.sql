USE PTPMUD;
GO

IF OBJECT_ID('quyen', 'U') IS NULL
BEGIN
    CREATE TABLE quyen (
        quyen_id INT IDENTITY(1,1) PRIMARY KEY,
        ma_quyen NVARCHAR(100) NOT NULL UNIQUE,
        ten_quyen NVARCHAR(255) NOT NULL,
        nhom_quyen NVARCHAR(100),
        mo_ta NVARCHAR(255)
    );
END
GO

IF OBJECT_ID('vai_tro_quyen', 'U') IS NULL
BEGIN
    CREATE TABLE vai_tro_quyen (
        vai_tro_id INT NOT NULL,
        quyen_id INT NOT NULL,
        PRIMARY KEY (vai_tro_id, quyen_id),
        FOREIGN KEY (vai_tro_id) REFERENCES vai_tro(vai_tro_id),
        FOREIGN KEY (quyen_id) REFERENCES quyen(quyen_id)
    );
END
GO





INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'POS_XEM', N'Xem POS / Sơ đồ bàn', N'Bán hàng', N'Cho phép xem màn bán hàng'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'POS_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'POS_THANH_TOAN', N'Thanh toán hóa đơn', N'Bán hàng', N'Cho phép thanh toán hóa đơn'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'POS_THANH_TOAN');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'DO_UONG_XEM', N'Xem đồ uống', N'Menu', N'Cho phép xem menu đồ uống'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'DO_UONG_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'BAN_XEM', N'Xem bàn', N'Bàn', N'Cho phép xem bàn'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'BAN_XEM');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'TAI_KHOAN_QUAN_LY', N'Quản lý tài khoản', N'Hệ thống', N'Cho phép quản lý tài khoản'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'TAI_KHOAN_QUAN_LY');

INSERT INTO quyen (ma_quyen, ten_quyen, nhom_quyen, mo_ta)
SELECT N'VAI_TRO_QUAN_LY', N'Quản lý vai trò', N'Hệ thống', N'Cho phép quản lý vai trò và phân quyền'
WHERE NOT EXISTS (SELECT 1 FROM quyen WHERE ma_quyen = N'VAI_TRO_QUAN_LY');
GO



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