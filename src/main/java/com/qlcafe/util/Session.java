package com.qlcafe.util;

import com.qlcafe.model.TaiKhoan;

/**
 * Lưu thông tin phiên đăng nhập hiện tại (đơn giản hóa cho app 1 máy, 1 người dùng tại 1 thời điểm).
 * Được set khi đăng nhập thành công, xóa khi đăng xuất.
 */
public class Session {

    private static TaiKhoan taiKhoanDangNhap;

    private Session() {
    }

    public static void dangNhap(TaiKhoan taiKhoan) {
        taiKhoanDangNhap = taiKhoan;
    }

    public static void dangXuat() {
        taiKhoanDangNhap = null;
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

    public static String getHoTen() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getHoTenNhanVien() : "";
    }

    public static String getTenVaiTro() {
        return taiKhoanDangNhap != null ? taiKhoanDangNhap.getTenVaiTro() : "";
    }

    public static boolean laAdmin() {
        return "Admin".equalsIgnoreCase(getTenVaiTro());
    }
}
