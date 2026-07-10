-- Migration: Đặt bàn trước theo giờ (Sơ đồ bàn / Đặt bàn trước).
-- Chạy 1 lần trên database PTPMUD đã tồn tại. Idempotent - chạy lại nhiều lần không lỗi.
-- KHÔNG thay đổi cấu trúc bảng ban_cafe hiện có (chỉ tham chiếu qua khóa ngoại ban_id).
USE PTPMUD;
GO

IF OBJECT_ID('dat_ban', 'U') IS NULL
BEGIN
    CREATE TABLE dat_ban (
        dat_ban_id INT IDENTITY(1,1) PRIMARY KEY,
        ban_id INT NOT NULL,
        ten_khach NVARCHAR(100) NOT NULL,
        so_dien_thoai NVARCHAR(20) NOT NULL,
        thoi_gian_dat DATETIME NOT NULL,
        so_nguoi INT NULL,
        ghi_chu NVARCHAR(255) NULL,
        trang_thai NVARCHAR(30) NOT NULL
            CONSTRAINT DF_dat_ban_trang_thai DEFAULT N'DangCho'
            CONSTRAINT CK_dat_ban_trang_thai CHECK (trang_thai IN (N'DangCho', N'DaNhanBan', N'QuaGio', N'DaHuy')),
        CONSTRAINT FK_dat_ban_ban FOREIGN KEY (ban_id) REFERENCES ban_cafe(ban_id)
    );

    CREATE INDEX IX_dat_ban_ban_trang_thai ON dat_ban(ban_id, trang_thai);
    CREATE INDEX IX_dat_ban_trang_thai_thoi_gian ON dat_ban(trang_thai, thoi_gian_dat);
END
GO
