package com.qlcafe.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Băm mật khẩu bằng SHA-256. Các tài khoản seed cũ trong DB đang lưu mật khẩu dạng
 * plaintext (vd. "123456") - TaiKhoanDAO.login so sánh cả hai dạng (hash mới và
 * plaintext cũ) để không phá vỡ đăng nhập hiện có; tài khoản tạo/đổi mật khẩu mới
 * qua ứng dụng sẽ luôn được băm.
 */
public class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String matKhauGoc) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(matKhauGoc.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | java.io.UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean khop(String matKhauNhap, String matKhauLuu) {
        if (matKhauLuu == null) return false;
        return matKhauLuu.equals(hash(matKhauNhap)) || matKhauLuu.equals(matKhauNhap);
    }
}
