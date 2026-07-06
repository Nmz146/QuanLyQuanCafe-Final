package com.qlcafe.model;

import java.time.LocalDate;

public class DoanhThu {
    private LocalDate ngay;
    private int soHoaDon;
    private double tongDoanhThu;

    // Dùng khi thống kê theo tháng/năm (nhãn "2026-07" hoặc "2026") thay vì một ngày cụ thể
    private String nhan;

    public DoanhThu() {
    }

    public DoanhThu(LocalDate ngay, int soHoaDon, double tongDoanhThu) {
        this.ngay = ngay;
        this.soHoaDon = soHoaDon;
        this.tongDoanhThu = tongDoanhThu;
    }

    public LocalDate getNgay() {
        return ngay;
    }

    public void setNgay(LocalDate ngay) {
        this.ngay = ngay;
    }

    public int getSoHoaDon() {
        return soHoaDon;
    }

    public void setSoHoaDon(int soHoaDon) {
        this.soHoaDon = soHoaDon;
    }

    public double getTongDoanhThu() {
        return tongDoanhThu;
    }

    public void setTongDoanhThu(double tongDoanhThu) {
        this.tongDoanhThu = tongDoanhThu;
    }

    public String getNhan() {
        return nhan;
    }

    public void setNhan(String nhan) {
        this.nhan = nhan;
    }
}