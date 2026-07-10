package com.qlcafe.model;

import java.time.LocalDateTime;

public class DatBan {
    private int datBanId;
    private int banId;
    private String tenKhach;
    private String soDienThoai;
    private LocalDateTime thoiGianDat;
    private Integer soNguoi;
    private String ghiChu;
    private String trangThai;

    // Trường tiện ích chỉ có khi JOIN sang ban_cafe (vd. getDatBanQuaGio) - không map cột thật.
    private String tenBan;

    public DatBan() {
    }

    public int getDatBanId() {
        return datBanId;
    }

    public void setDatBanId(int datBanId) {
        this.datBanId = datBanId;
    }

    public int getBanId() {
        return banId;
    }

    public void setBanId(int banId) {
        this.banId = banId;
    }

    public String getTenKhach() {
        return tenKhach;
    }

    public void setTenKhach(String tenKhach) {
        this.tenKhach = tenKhach;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public LocalDateTime getThoiGianDat() {
        return thoiGianDat;
    }

    public void setThoiGianDat(LocalDateTime thoiGianDat) {
        this.thoiGianDat = thoiGianDat;
    }

    public Integer getSoNguoi() {
        return soNguoi;
    }

    public void setSoNguoi(Integer soNguoi) {
        this.soNguoi = soNguoi;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getTenBan() {
        return tenBan;
    }

    public void setTenBan(String tenBan) {
        this.tenBan = tenBan;
    }
}
