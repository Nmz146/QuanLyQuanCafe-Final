package com.qlcafe.model;

public class BanCafe {
    private int banId;
    private String maBan;
    private String tenBan;
    private String khuVuc;
    private int sucChua;
    private String trangThai;
    private int viTriX;
    private int viTriY;

    public BanCafe() {
    }

    public BanCafe(int banId, String maBan, String tenBan,
                   String khuVuc, int sucChua, String trangThai) {
        this.banId = banId;
        this.maBan = maBan;
        this.tenBan = tenBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;
        this.trangThai = trangThai;
    }

    public BanCafe(int banId, String maBan, String tenBan,
                   String khuVuc, int sucChua, String trangThai,
                   int viTriX, int viTriY) {
        this.banId = banId;
        this.maBan = maBan;
        this.tenBan = tenBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;
        this.trangThai = trangThai;
        this.viTriX = viTriX;
        this.viTriY = viTriY;
    }

    public int getBanId() {
        return banId;
    }

    public void setBanId(int banId) {
        this.banId = banId;
    }

    public String getMaBan() {
        return maBan;
    }

    public void setMaBan(String maBan) {
        this.maBan = maBan;
    }

    public String getTenBan() {
        return tenBan;
    }

    public void setTenBan(String tenBan) {
        this.tenBan = tenBan;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public void setKhuVuc(String khuVuc) {
        this.khuVuc = khuVuc;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public int getViTriX() {
        return viTriX;
    }

    public void setViTriX(int viTriX) {
        this.viTriX = viTriX;
    }

    public int getViTriY() {
        return viTriY;
    }

    public void setViTriY(int viTriY) {
        this.viTriY = viTriY;
    }

    @Override
    public String toString() {
        return tenBan;
    }
}