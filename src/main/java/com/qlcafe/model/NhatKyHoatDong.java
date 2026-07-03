package com.qlcafe.model;

import java.time.LocalDateTime;

public class NhatKyHoatDong {

    private int nhatKyId;
    private Integer taiKhoanId;
    private String hanhDong;
    private String doiTuong;
    private Integer doiTuongId;
    private String noiDung;
    private LocalDateTime thoiGian;

    public NhatKyHoatDong() {
    }

    public NhatKyHoatDong(Integer taiKhoanId, String hanhDong, String doiTuong,
                          Integer doiTuongId, String noiDung) {
        this.taiKhoanId = taiKhoanId;
        this.hanhDong = hanhDong;
        this.doiTuong = doiTuong;
        this.doiTuongId = doiTuongId;
        this.noiDung = noiDung;
    }

    public int getNhatKyId() {
        return nhatKyId;
    }

    public void setNhatKyId(int nhatKyId) {
        this.nhatKyId = nhatKyId;
    }

    public Integer getTaiKhoanId() {
        return taiKhoanId;
    }

    public void setTaiKhoanId(Integer taiKhoanId) {
        this.taiKhoanId = taiKhoanId;
    }

    public String getHanhDong() {
        return hanhDong;
    }

    public void setHanhDong(String hanhDong) {
        this.hanhDong = hanhDong;
    }

    public String getDoiTuong() {
        return doiTuong;
    }

    public void setDoiTuong(String doiTuong) {
        this.doiTuong = doiTuong;
    }

    public Integer getDoiTuongId() {
        return doiTuongId;
    }

    public void setDoiTuongId(Integer doiTuongId) {
        this.doiTuongId = doiTuongId;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(LocalDateTime thoiGian) {
        this.thoiGian = thoiGian;
    }
}