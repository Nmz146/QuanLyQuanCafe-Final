package com.qlcafe.model;

public class TopDoUong {
    private String maMon;
    private String tenMon;
    private String tenLoai;
    private int soLuongBan;
    private double tongTien;
    private double tyTrongPhanTram;

    public TopDoUong() {
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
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
