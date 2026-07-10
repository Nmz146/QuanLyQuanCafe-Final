package com.qlcafe.dao;

import com.qlcafe.model.TaiKhoan;
import com.qlcafe.util.DBConnection;
import com.qlcafe.util.PasswordUtil;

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
                  AND tk.trang_thai = N'HoatDong'
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String matKhauLuu = rs.getString("mat_khau_hash");

                    if (!PasswordUtil.khop(password, matKhauLuu)) {
                        return null;
                    }

                    TaiKhoan tk = new TaiKhoan();
                    tk.setTaiKhoanId(rs.getInt("tai_khoan_id"));
                    tk.setTenDangNhap(rs.getString("ten_dang_nhap"));
                    tk.setMatKhauHash(matKhauLuu);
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

    public java.util.List<TaiKhoan> getAll() {
        java.util.List<TaiKhoan> list = new java.util.ArrayList<>();

        String sql = """
                SELECT tk.tai_khoan_id, tk.ten_dang_nhap, tk.mat_khau_hash,
                       tk.nhan_vien_id, tk.vai_tro_id, tk.trang_thai, tk.lan_dang_nhap_cuoi,
                       nv.ho_ten AS ho_ten_nhan_vien, vt.ten_vai_tro
                FROM tai_khoan tk
                JOIN nhan_vien nv ON tk.nhan_vien_id = nv.nhan_vien_id
                JOIN vai_tro vt ON tk.vai_tro_id = vt.vai_tro_id
                ORDER BY tk.tai_khoan_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private TaiKhoan mapResultSet(ResultSet rs) throws SQLException {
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

        return tk;
    }

    /** Tạo tài khoản mới - matKhauGoc là mật khẩu dạng thô, sẽ được băm trước khi lưu. */
    public boolean insert(TaiKhoan tk, String matKhauGoc) {
        String sql = """
                INSERT INTO tai_khoan
                (ten_dang_nhap, mat_khau_hash, nhan_vien_id, vai_tro_id, trang_thai)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tk.getTenDangNhap());
            ps.setString(2, PasswordUtil.hash(matKhauGoc));
            ps.setInt(3, tk.getNhanVienId());
            ps.setInt(4, tk.getVaiTroId());
            ps.setString(5, tk.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    /** Cập nhật tài khoản (không đổi mật khẩu) - dùng cho sửa vai trò/trạng thái/nhân viên gắn kèm. */
    public boolean update(TaiKhoan tk) {
        String sql = """
                UPDATE tai_khoan
                SET ten_dang_nhap = ?,
                    nhan_vien_id = ?,
                    vai_tro_id = ?,
                    trang_thai = ?
                WHERE tai_khoan_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tk.getTenDangNhap());
            ps.setInt(2, tk.getNhanVienId());
            ps.setInt(3, tk.getVaiTroId());
            ps.setString(4, tk.getTrangThai());
            ps.setInt(5, tk.getTaiKhoanId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean doiMatKhau(int taiKhoanId, String matKhauMoi) {
        String sql = "UPDATE tai_khoan SET mat_khau_hash = ? WHERE tai_khoan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, PasswordUtil.hash(matKhauMoi));
            ps.setInt(2, taiKhoanId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int taiKhoanId) {
        String sql = "DELETE FROM tai_khoan WHERE tai_khoan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, taiKhoanId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsTenDangNhap(String tenDangNhap) {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE ten_dang_nhap = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenDangNhap);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsTenDangNhapKhacId(String tenDangNhap, int excludeId) {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE ten_dang_nhap = ? AND tai_khoan_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenDangNhap);
            ps.setInt(2, excludeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsNhanVienId(int nhanVienId) {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE nhan_vien_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsNhanVienIdKhacId(int nhanVienId, int excludeId) {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE nhan_vien_id = ? AND tai_khoan_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);
            ps.setInt(2, excludeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}