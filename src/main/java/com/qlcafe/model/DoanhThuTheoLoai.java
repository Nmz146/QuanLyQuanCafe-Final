package com.qlcafe.model;

public class DoanhThuTheoLoai {
    private String tenLoai;
    private int soLuongBan;
    private double tongTien;
    private double tyTrongPhanTram;

    public DoanhThuTheoLoai() {
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public int getSoLuongBan() {
        return soLuongBan;
    }

    public void setSoLuongBan(int soLuongBan) {
        this.soLuongBan = soLuongBan;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

    public double getTyTrongPhanTram() {
        return tyTrongPhanTram;
    }

    public void setTyTrongPhanTram(double tyTrongPhanTram) {
        this.tyTrongPhanTram = tyTrongPhanTram;
    }
}
