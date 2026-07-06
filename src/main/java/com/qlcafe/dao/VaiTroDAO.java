package com.qlcafe.dao;

import com.qlcafe.model.VaiTro;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VaiTroDAO {

    public List<VaiTro> getAll() {
        List<VaiTro> list = new ArrayList<>();
        String sql = "SELECT vai_tro_id, ten_vai_tro, mo_ta, trang_thai FROM vai_tro ORDER BY vai_tro_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(VaiTro vt) {
        String sql = "INSERT INTO vai_tro (ten_vai_tro, mo_ta, trang_thai) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vt.getTenVaiTro());
            ps.setString(2, vt.getMoTa());
            ps.setString(3, vt.getTrangThai() == null ? "HoatDong" : vt.getTrangThai());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(VaiTro vt) {
        String sql = "UPDATE vai_tro SET ten_vai_tro = ?, mo_ta = ?, trang_thai = ? WHERE vai_tro_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vt.getTenVaiTro());
            ps.setString(2, vt.getMoTa());
            ps.setString(3, vt.getTrangThai() == null ? "HoatDong" : vt.getTrangThai());
            ps.setInt(4, vt.getVaiTroId());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int vaiTroId) {
        String sql = "DELETE FROM vai_tro WHERE vai_tro_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vaiTroId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsTenVaiTro(String tenVaiTro) {
        String sql = "SELECT COUNT(*) FROM vai_tro WHERE ten_vai_tro = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenVaiTro);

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

    public boolean existsTenVaiTroKhacId(String tenVaiTro, int excludeId) {
        String sql = "SELECT COUNT(*) FROM vai_tro WHERE ten_vai_tro = ? AND vai_tro_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenVaiTro);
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

    /** Vai trò đã được gán cho ít nhất 1 tài khoản hay chưa - dùng để chặn xóa vai trò đang dùng. */
    public boolean isUsedByTaiKhoan(int vaiTroId) {
        String sql = "SELECT COUNT(*) FROM tai_khoan WHERE vai_tro_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vaiTroId);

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

    private VaiTro map(ResultSet rs) throws SQLException {
        VaiTro vt = new VaiTro();
        vt.setVaiTroId(rs.getInt("vai_tro_id"));
        vt.setTenVaiTro(rs.getString("ten_vai_tro"));
        vt.setMoTa(rs.getString("mo_ta"));
        vt.setTrangThai(rs.getString("trang_thai"));
        return vt;
    }
}
