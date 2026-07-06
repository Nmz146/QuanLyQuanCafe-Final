package com.qlcafe.model;

public class NguyenLieu {

    private int nguyenLieuId;
    private String maNguyenLieu;
    private String tenNguyenLieu;
    private String donViTinh;
    private double soLuongTon;
    private double mucCanhBao;
    private double giaNhapGanNhat;
    private String trangThai;

    public NguyenLieu() {
    }

    public NguyenLieu(int nguyenLieuId, String maNguyenLieu, String tenNguyenLieu, String donViTinh,
                       double soLuongTon, double mucCanhBao, double giaNhapGanNhat, String trangThai) {
        this.nguyenLieuId = nguyenLieuId;
        this.maNguyenLieu = maNguyenLieu;
        this.tenNguyenLieu = tenNguyenLieu;
        this.donViTinh = donViTinh;
        this.soLuongTon = soLuongTon;
        this.mucCanhBao = mucCanhBao;
        this.giaNhapGanNhat = giaNhapGanNhat;
        this.trangThai = trangThai;
    }

    public int getNguyenLieuId() {
        return nguyenLieuId;
    }

    public void setNguyenLieuId(int nguyenLieuId) {
        this.nguyenLieuId = nguyenLieuId;
    }

    public String getMaNguyenLieu() {
        return maNguyenLieu;
    }

    public void setMaNguyenLieu(String maNguyenLieu) {
        this.maNguyenLieu = maNguyenLieu;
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

    public double getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(double soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public double getMucCanhBao() {
        return mucCanhBao;
    }

    public void setMucCanhBao(double mucCanhBao) {
        this.mucCanhBao = mucCanhBao;
    }

    public double getGiaNhapGanNhat() {
        return giaNhapGanNhat;
    }

    public void setGiaNhapGanNhat(double giaNhapGanNhat) {
        this.giaNhapGanNhat = giaNhapGanNhat;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    @Override
    public String toString() {
        return tenNguyenLieu + " - " + soLuongTon;
    }
}
