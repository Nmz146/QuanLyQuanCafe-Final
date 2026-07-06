package com.qlcafe.model;

import java.time.LocalDate;

public class DoanhThu {
    private LocalDate ngay;
    private int soHoaDon;
    private double tongDoanhThu;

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
}