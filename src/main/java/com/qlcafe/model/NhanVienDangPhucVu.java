package com.qlcafe.model;

import java.time.LocalDateTime;

/**
 * DTO chỉ dùng để hiển thị (không map trực tiếp 1 bảng), phục vụ khu vực
 * "Nhân viên đang phục vụ" thời gian thực trên Sơ đồ bàn.
 */
public class NhanVienDangPhucVu {
    private String tenNhanVien;
    private String tenBan; // null/"" nếu là đơn mang đi
    private LocalDateTime thoiGianMo;

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getTenBan() {
        return tenBan;
    }

    public void setTenBan(String tenBan) {
        this.tenBan = tenBan;
    }

    public LocalDateTime getThoiGianMo() {
        return thoiGianMo;
    }

    public void setThoiGianMo(LocalDateTime thoiGianMo) {
        this.thoiGianMo = thoiGianMo;
    }
}
