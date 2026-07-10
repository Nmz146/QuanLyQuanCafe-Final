package com.qlcafe.util;

import com.qlcafe.model.TaiKhoan;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


public class Session {

    private static TaiKhoan taiKhoanDangNhap;
    private static Set<String> danhSachQuyen = new HashSet<>();

    private Session() {
    }

    public static void dangNhap(TaiKhoan taiKhoan) {
        taiKhoanDangNhap = taiKhoan;
    }


    public static void napQuyen(Set<String> maQuyen) {
        danhSachQuyen = maQuyen != null ? new HashSet<>(maQuyen) : new HashSet<>();
    }

    public static void dangXuat() {
        taiKhoanDangNhap = null;
        danhSachQuyen = new HashSet<>();
    }

    public static TaiKhoan getTaiKhoan() {
        return taiKhoanDangNhap;
    }

    public static int getTaiKhoanId() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getTaiKhoanId() : 0;
    }

    public static int getNhanVienId() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getNhanVienId() : 0;
    }

    public static String getTenDangNhap() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getTenDangNhap() : "";
    }

    public static String getHoTen() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getHoTenNhanVien() : "";
    }

    public static String getTenVaiTro() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getTenVaiTro() : "";
    }

    public static boolean laAdmin() {
        return "Admin".equalsIgnoreCase(getTenVaiTro());
    }


    public static Set<String> getDanhSachQuyen() {
        return Collections.unmodifiableSet(danhSachQuyen);
    }


    public static boolean hasPermission(String maQuyen) {
        if (laAdmin()) {
            return true;
        }
        return maQuyen != null && danhSachQuyen.contains(maQuyen);
    }
}
