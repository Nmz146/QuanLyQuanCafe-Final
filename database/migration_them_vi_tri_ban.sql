-- Migration: thêm tọa độ hiển thị cho sơ đồ bàn (Sơ đồ bàn thời gian thực)
-- Chạy 1 lần trên database PTPMUD đã tồn tại.
USE PTPMUD;
GO

ALTER TABLE ban_cafe ADD vi_tri_x INT NOT NULL DEFAULT 0;
ALTER TABLE ban_cafe ADD vi_tri_y INT NOT NULL DEFAULT 0;
GO
