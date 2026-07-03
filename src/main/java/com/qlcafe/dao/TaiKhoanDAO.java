package com.qlcafe.dao;

import com.qlcafe.model.TaiKhoan;
import com.qlcafe.util.DBConnection;

import java.sql.*;

public class TaiKhoanDAO {

    public TaiKhoan login(String username, String password) {
        String sql = """
                SELECT tai_khoan_id, ten_dang_nhap, mat_khau_hash,
                       nhan_vien_id, vai_tro_id, trang_thai, lan_dang_nhap_cuoi
                FROM tai_khoan
                WHERE ten_dang_nhap = ?
                  AND mat_khau_hash = ?
                  AND trang_thai = N'HoatDong'
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TaiKhoan tk = new TaiKhoan();
                    tk.setTaiKhoanId(rs.getInt("tai_khoan_id"));
                    tk.setTenDangNhap(rs.getString("ten_dang_nhap"));
                    tk.setMatKhauHash(rs.getString("mat_khau_hash"));
                    tk.setNhanVienId(rs.getInt("nhan_vien_id"));
                    tk.setVaiTroId(rs.getInt("vai_tro_id"));
                    tk.setTrangThai(rs.getString("trang_thai"));

                    Timestamp lastLogin = rs.getTimestamp("lan_dang_nhap_cuoi");
                    if (lastLogin != null) {
                        tk.setLanDangNhapCuoi(lastLogin.toLocalDateTime());
                    }

                    updateLastLogin(tk.getTaiKhoanId());
                    return tk;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateLastLogin(int taiKhoanId) {
        String sql = "UPDATE tai_khoan SET lan_dang_nhap_cuoi = GETDATE() WHERE tai_khoan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, taiKhoanId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}