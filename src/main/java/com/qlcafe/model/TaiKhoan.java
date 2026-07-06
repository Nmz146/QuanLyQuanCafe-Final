package com.qlcafe.model;

import java.time.LocalDateTime;

public class TaiKhoan {
    private int taiKhoanId;
    private String tenDangNhap;
    private String matKhauHash;
    private int nhanVienId;
    private int vaiTroId;
    private String trangThai;
    private LocalDateTime lanDangNhapCuoi;

    // Trường tiện ích, không map cột riêng trong bảng tai_khoan - chỉ nạp kèm khi JOIN lúc đăng nhập
    private String hoTenNhanVien;
    private String tenVaiTro;

    public TaiKhoan() {
    }

    public TaiKhoan(int taiKhoanId, String tenDangNhap, String matKhauHash,
                    int nhanVienId, int vaiTroId, String trangThai,
                    LocalDateTime lanDangNhapCuoi) {
        this.taiKhoanId = taiKhoanId;
        this.tenDangNhap = tenDangNhap;
        this.matKhauHash = matKhauHash;
        this.nhanVienId = nhanVienId;
        this.vaiTroId = vaiTroId;
        this.trangThai = trangThai;
        this.lanDangNhapCuoi = lanDangNhapCuoi;
    }

    public int getTaiKhoanId() {
        return taiKhoanId;
    }

    public void setTaiKhoanId(int taiKhoanId) {
        this.taiKhoanId = taiKhoanId;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhauHash() {
        return matKhauHash;
    }

    public void setMatKhauHash(String matKhauHash) {
        this.matKhauHash = matKhauHash;
    }

    public int getNhanVienId() {
        return nhanVienId;
    }

    public void setNhanVienId(int nhanVienId) {
        this.nhanVienId = nhanVienId;
    }

    public int getVaiTroId() {
        return vaiTroId;
    }

    public void setVaiTroId(int vaiTroId) {
        this.vaiTroId = vaiTroId;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public LocalDateTime getLanDangNhapCuoi() {
        return lanDangNhapCuoi;
    }

    public void setLanDangNhapCuoi(LocalDateTime lanDangNhapCuoi) {
        this.lanDangNhapCuoi = lanDangNhapCuoi;
    }

    public String getHoTenNhanVien() {
        return hoTenNhanVien;
    }

    public void setHoTenNhanVien(String hoTenNhanVien) {
        this.hoTenNhanVien = hoTenNhanVien;
    }

    public String getTenVaiTro() {
        return tenVaiTro;
    }

    public void setTenVaiTro(String tenVaiTro) {
        this.tenVaiTro = tenVaiTro;
    }
}