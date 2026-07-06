package com.qlcafe.model;

public class VaiTro {
    private int vaiTroId;
    private String tenVaiTro;
    private String moTa;
    private String trangThai;

    public VaiTro() {
    }

    public VaiTro(int vaiTroId, String tenVaiTro, String moTa, String trangThai) {
        this.vaiTroId = vaiTroId;
        this.tenVaiTro = tenVaiTro;
        this.moTa = moTa;
        this.trangThai = trangThai;
    }

    public int getVaiTroId() {
        return vaiTroId;
    }

    public void setVaiTroId(int vaiTroId) {
        this.vaiTroId = vaiTroId;
    }

    public String getTenVaiTro() {
        return tenVaiTro;
    }

    public void setTenVaiTro(String tenVaiTro) {
        this.tenVaiTro = tenVaiTro;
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

    @Override
    public String toString() {
        return tenVaiTro;
    }
}
