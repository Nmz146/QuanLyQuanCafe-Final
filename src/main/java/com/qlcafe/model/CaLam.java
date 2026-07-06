package com.qlcafe.model;

import java.time.LocalTime;

public class CaLam {
    private int caLamId;
    private String tenCa;
    private LocalTime gioBatDau;
    private LocalTime gioKetThuc;

    public CaLam() {
    }

    public CaLam(int caLamId, String tenCa, LocalTime gioBatDau, LocalTime gioKetThuc) {
        this.caLamId = caLamId;
        this.tenCa = tenCa;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
    }

    public int getCaLamId() {
        return caLamId;
    }

    public void setCaLamId(int caLamId) {
        this.caLamId = caLamId;
    }

    public String getTenCa() {
        return tenCa;
    }

    public void setTenCa(String tenCa) {
        this.tenCa = tenCa;
    }

    public LocalTime getGioBatDau() {
        return gioBatDau;
    }

    public void setGioBatDau(LocalTime gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    public LocalTime getGioKetThuc() {
        return gioKetThuc;
    }

    public void setGioKetThuc(LocalTime gioKetThuc) {
        this.gioKetThuc = gioKetThuc;
    }

    @Override
    public String toString() {
        return tenCa + " (" + gioBatDau + " - " + gioKetThuc + ")";
    }
}
