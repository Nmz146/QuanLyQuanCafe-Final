package com.qlcafe.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Băm SHA-256. Tài khoản seed cũ còn lưu plaintext nên khop() so sánh cả 2 dạng,
// tài khoản tạo/đổi mật khẩu mới qua app thì luôn được băm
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
