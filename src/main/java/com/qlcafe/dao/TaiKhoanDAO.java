package com.qlcafe.dao;

import com.qlcafe.model.TaiKhoan;
import com.qlcafe.util.DBConnection;

import java.sql.*;

public class TaiKhoanDAO {

    public TaiKhoan login(String username, String password) {
        String sql = """
                SELECT tk.tai_khoan_id, tk.ten_dang_nhap, tk.mat_khau_hash,
                       tk.nhan_vien_id, tk.vai_tro_id, tk.trang_thai, tk.lan_dang_nhap_cuoi,
                       nv.ho_ten AS ho_ten_nhan_vien, vt.ten_vai_tro
                FROM tai_khoan tk
                JOIN nhan_vien nv ON tk.nhan_vien_id = nv.nhan_vien_id
                JOIN vai_tro vt ON tk.vai_tro_id = vt.vai_tro_id
                WHERE tk.ten_dang_nhap = ?
                  AND tk.mat_khau_hash = ?
                  AND tk.trang_thai = N'HoatDong'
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
                    tk.setHoTenNhanVien(rs.getString("ho_ten_nhan_vien"));
                    tk.setTenVaiTro(rs.getString("ten_vai_tro"));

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