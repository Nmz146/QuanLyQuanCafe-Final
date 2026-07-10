package com.qlcafe.model;
import java.time.LocalDateTime;

public class DoUong {
    private int doUongId;
    private String maMon;
    private String tenMon;
    private int loaiId;
    private double donGia;
    private String donViTinh;
    private String moTa;
    private String trangThai;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String tenLoai;
    private String hinhAnh;

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public DoUong() {
    }

    public DoUong(int doUongId, String maMon, String tenMon, int loaiId,
                  double donGia, String donViTinh, String moTa,
                  String trangThai, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.doUongId = doUongId;
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.loaiId = loaiId;
        this.donGia = donGia;
        this.donViTinh = donViTinh;
        this.moTa = moTa;
        this.trangThai = trangThai;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getDoUongId() {
        return doUongId;
    }

    public void setDoUongId(int doUongId) {
        this.doUongId = doUongId;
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

    public int getLoaiId() {
        return loaiId;
    }

    public void setLoaiId(int loaiId) {
        this.loaiId = loaiId;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return tenMon + " - " + donGia;
    }
}

