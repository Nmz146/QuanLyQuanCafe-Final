
USE PTPMUD;
GO

CREATE TABLE ca_lam (
    ca_lam_id INT IDENTITY(1,1) PRIMARY KEY,
    ten_ca NVARCHAR(50) NOT NULL,
    gio_bat_dau TIME NOT NULL,
    gio_ket_thuc TIME NOT NULL
);
GO

CREATE TABLE phan_ca (
    phan_ca_id INT IDENTITY(1,1) PRIMARY KEY,
    nhan_vien_id INT NOT NULL,
    ca_lam_id INT NOT NULL,
    ngay_lam DATE NOT NULL,
    ghi_chu NVARCHAR(255),
    CONSTRAINT FK_phanca_nhanvien FOREIGN KEY (nhan_vien_id) REFERENCES nhan_vien(nhan_vien_id),
    CONSTRAINT FK_phanca_calam FOREIGN KEY (ca_lam_id) REFERENCES ca_lam(ca_lam_id)
);
GO

CREATE INDEX idx_phanca_ngay ON phan_ca(ngay_lam);
CREATE INDEX idx_phanca_nhanvien ON phan_ca(nhan_vien_id);
GO

INSERT INTO ca_lam (ten_ca, gio_bat_dau, gio_ket_thuc) VALUES
(N'Ca Sáng', '06:00', '12:00'),
(N'Ca Chiều', '12:00', '18:00'),
(N'Ca Tối', '18:00', '23:00');
GO
