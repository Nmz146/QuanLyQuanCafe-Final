package com.qlcafe.model;

import java.time.LocalDateTime;

public class HoaDon {

    private int hoaDonId;
    private String maHoaDon;
    private Integer banId;
    private int taiKhoanId;
    private String loaiHoaDon;
    private LocalDateTime thoiGianMo;
    private LocalDateTime thoiGianThanhToan;
    private String trangThai;
    private double tongTien;

    // Trường tiện ích, nạp kèm khi JOIN để hiển thị/lọc - không map cột riêng trong bảng hoa_don
    private String tenNhanVien;
    private int nhanVienId;

    public HoaDon() {
    }

    public HoaDon(int hoaDonId, String maHoaDon, Integer banId, int taiKhoanId,
                  String loaiHoaDon, LocalDateTime thoiGianMo,
                  LocalDateTime thoiGianThanhToan, String trangThai,
                  double tongTien) {
        this.hoaDonId = hoaDonId;
        this.maHoaDon = maHoaDon;
        this.banId = banId;
        this.taiKhoanId = taiKhoanId;
        this.loaiHoaDon = loaiHoaDon;
        this.thoiGianMo = thoiGianMo;
        this.thoiGianThanhToan = thoiGianThanhToan;
        this.trangThai = trangThai;
        this.tongTien = tongTien;
    }

    public int getHoaDonId() {
        return hoaDonId;
    }

    public void setHoaDonId(int hoaDonId) {
        this.hoaDonId = hoaDonId;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public Integer getBanId() {
        return banId;
    }

    public void setBanId(Integer banId) {
        this.banId = banId;
    }

    public int getTaiKhoanId() {
        return taiKhoanId;
    }

    public void setTaiKhoanId(int taiKhoanId) {
        this.taiKhoanId = taiKhoanId;
    }

    public String getLoaiHoaDon() {
        return loaiHoaDon;
    }

    public void setLoaiHoaDon(String loaiHoaDon) {
        this.loaiHoaDon = loaiHoaDon;
    }

    public LocalDateTime getThoiGianMo() {
        return thoiGianMo;
    }

    public void setThoiGianMo(LocalDateTime thoiGianMo) {
        this.thoiGianMo = thoiGianMo;
    }

    public LocalDateTime getThoiGianThanhToan() {
        return thoiGianThanhToan;
    }

    public void setThoiGianThanhToan(LocalDateTime thoiGianThanhToan) {
        this.thoiGianThanhToan = thoiGianThanhToan;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public int getNhanVienId() {
        return nhanVienId;
    }

    public void setNhanVienId(int nhanVienId) {
        this.nhanVienId = nhanVienId;
    }
}