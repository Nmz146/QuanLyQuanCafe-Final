package com.qlcafe.model;

public class ChiTietHoaDon {

    private int chiTietId;
    private int hoaDonId;
    private int doUongId;
    private int soLuong;
    private double donGia;
    private double thanhTien;

    // Trường tiện ích, nạp kèm khi JOIN để hiển thị - không map cột riêng
    private String tenMon;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(int chiTietId, int hoaDonId, int doUongId,
                         int soLuong, double donGia, double thanhTien) {
        this.chiTietId = chiTietId;
        this.hoaDonId = hoaDonId;
        this.doUongId = doUongId;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }

    public int getChiTietId() {
        return chiTietId;
    }

    public void setChiTietId(int chiTietId) {
        this.chiTietId = chiTietId;
    }

    public int getHoaDonId() {
        return hoaDonId;
    }

    public void setHoaDonId(int hoaDonId) {
        this.hoaDonId = hoaDonId;
    }

    public int getDoUongId() {
        return doUongId;
    }

    public void setDoUongId(int doUongId) {
        this.doUongId = doUongId;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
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

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }
}