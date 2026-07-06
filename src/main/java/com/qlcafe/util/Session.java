package com.qlcafe.util;

import com.qlcafe.model.TaiKhoan;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Lưu thông tin phiên đăng nhập hiện tại (đơn giản hóa cho app 1 máy, 1 người dùng tại 1 thời điểm).
 * Được set khi đăng nhập thành công, xóa khi đăng xuất. Từ khi có phân quyền chi tiết,
 * còn giữ luôn danh sách mã quyền (ma_quyen) của vai trò đang đăng nhập, nạp bởi
 * DangNhapController ngay sau Session.dangNhap(taiKhoan) qua Session.napQuyen(...).
 */
public class Session {

    private static TaiKhoan taiKhoanDangNhap;
    private static Set<String> danhSachQuyen = new HashSet<>();

    private Session() {
    }

    public static void dangNhap(TaiKhoan taiKhoan) {
        taiKhoanDangNhap = taiKhoan;
    }

    /** Nạp tập mã quyền của vai trò đang đăng nhập - gọi ngay sau dangNhap(taiKhoan). */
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

    /** Danh sách mã quyền hiện có (bất biến, chỉ để xem/duyệt). */
    public static Set<String> getDanhSachQuyen() {
        return Collections.unmodifiableSet(danhSachQuyen);
    }

    /**
     * Có quyền maQuyen hay không. Admin luôn được coi là có mọi quyền (an toàn cho trường
     * hợp thêm quyền mới sau này mà quên gán lại cho vai trò Admin trong DB) - các vai trò
     * khác tuân thủ đúng những gì đã được gán trong bảng vai_tro_quyen.
     */
    public static boolean hasPermission(String maQuyen) {
        if (laAdmin()) {
            return true;
        }
        return maQuyen != null && danhSachQuyen.contains(maQuyen);
    }
}
