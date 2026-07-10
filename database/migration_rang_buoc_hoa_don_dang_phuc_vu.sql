
USE PTPMUD;
GO


CREATE UNIQUE INDEX UQ_hoa_don_ban_dang_phuc_vu
    ON hoa_don(ban_id)
    WHERE trang_thai = N'DangPhucVu' AND ban_id IS NOT NULL;
GO
