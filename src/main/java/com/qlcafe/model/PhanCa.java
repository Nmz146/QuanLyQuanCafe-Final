package com.qlcafe.model;

import java.time.LocalDate;

public class PhanCa {
    private int phanCaId;
    private int nhanVienId;
    private int caLamId;
    private LocalDate ngayLam;
    private String ghiChu;

    // Các trường tiện ích, chỉ dùng để hiển thị (được nạp kèm khi JOIN, không map cột riêng trong DB)
    private String tenNhanVien;
    private String tenCa;

    public PhanCa() {
    }

    public int getPhanCaId() {
        return phanCaId;
    }

    public void setPhanCaId(int phanCaId) {
        this.phanCaId = phanCaId;
    }

    public int getNhanVienId() {
        return nhanVienId;
    }

    public void setNhanVienId(int nhanVienId) {
        this.nhanVienId = nhanVienId;
    }

    public int getCaLamId() {
        return caLamId;
    }

    public void setCaLamId(int caLamId) {
        this.caLamId = caLamId;
    }

    public LocalDate getNgayLam() {
        return ngayLam;
    }

    public void setNgayLam(LocalDate ngayLam) {
        this.ngayLam = ngayLam;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getTenCa() {
        return tenCa;
    }

    public void setTenCa(String tenCa) {
        this.tenCa = tenCa;
    }
}
