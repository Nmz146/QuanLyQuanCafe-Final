-- Migration: thêm cột hình ảnh cho đồ uống (chỉ lưu TÊN FILE, ảnh thật nằm ở
-- src/main/resources/images/drinks/). Chạy 1 lần trên database PTPMUD đã tồn tại.

USE PTPMUD;
GO

IF NOT EXISTS (
    SELECT 1 FROM sys.columns
    WHERE object_id = OBJECT_ID('do_uong') AND name = 'hinh_anh'
)
BEGIN
    ALTER TABLE do_uong ADD hinh_anh NVARCHAR(255) NULL;
END
GO

UPDATE do_uong
SET hinh_anh = N'default_drink.png'
WHERE hinh_anh IS NULL OR LTRIM(RTRIM(hinh_anh)) = '';
GO
