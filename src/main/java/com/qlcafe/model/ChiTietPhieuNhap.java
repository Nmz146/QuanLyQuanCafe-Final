package com.qlcafe.model;

public class ChiTietPhieuNhap {
    private int chiTietPhieuNhapId;
    private int phieuNhapId;
    private int nguyenLieuId;
    private double soLuong;
    private double donGia;
    private double thanhTien;

    // Trường tiện ích, nạp kèm khi JOIN để hiển thị - không map cột riêng
    private String tenNguyenLieu;
    private String donViTinh;

    public ChiTietPhieuNhap() {
    }

    public int getChiTietPhieuNhapId() {
        return chiTietPhieuNhapId;
    }

    public void setChiTietPhieuNhapId(int chiTietPhieuNhapId) {
        this.chiTietPhieuNhapId = chiTietPhieuNhapId;
    }

    public int getPhieuNhapId() {
        return phieuNhapId;
    }

    public void setPhieuNhapId(int phieuNhapId) {
        this.phieuNhapId = phieuNhapId;
    }

    public int getNguyenLieuId() {
        return nguyenLieuId;
    }

    public void setNguyenLieuId(int nguyenLieuId) {
        this.nguyenLieuId = nguyenLieuId;
    }

    public double getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(double soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

    public String getTenNguyenLieu() {
        return tenNguyenLieu;
    }

    public void setTenNguyenLieu(String tenNguyenLieu) {
        this.tenNguyenLieu = tenNguyenLieu;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }
}
