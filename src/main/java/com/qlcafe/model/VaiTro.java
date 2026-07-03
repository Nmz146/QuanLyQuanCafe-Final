package com.qlcafe.model;

public class VaiTro {
    private int vaiTroId;
    private String tenVaiTro;
    private String moTa;

    public VaiTro() {
    }

    public VaiTro(int vaiTroId, String tenVaiTro, String moTa) {
        this.vaiTroId = vaiTroId;
        this.tenVaiTro = tenVaiTro;
        this.moTa = moTa;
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

    @Override
    public String toString() {
        return tenVaiTro;
    }
}