package com.qlcafe.dao;

import com.qlcafe.model.NhaCungCap;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAO {

    public List<NhaCungCap> getAll() {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = """
            SELECT nha_cung_cap_id, ma_ncc, ten_ncc, so_dien_thoai, email, dia_chi
            FROM nha_cung_cap
            ORDER BY nha_cung_cap_id ASC
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public NhaCungCap getById(int id) {
        String sql = """
            SELECT nha_cung_cap_id, ma_ncc, ten_ncc, so_dien_thoai, email, dia_chi
            FROM nha_cung_cap
            WHERE nha_cung_cap_id = ?
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean insert(NhaCungCap ncc) {
        String sql = "INSERT INTO nha_cung_cap (ma_ncc, ten_ncc, so_dien_thoai, email, dia_chi) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ncc.getMaNcc());
            ps.setString(2, ncc.getTenNcc());
            ps.setString(3, ncc.getSoDienThoai());
            ps.setString(4, ncc.getEmail());
            ps.setString(5, ncc.getDiaChi());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(NhaCungCap ncc) {
        String sql = """
            UPDATE nha_cung_cap
            SET ma_ncc = ?, ten_ncc = ?, so_dien_thoai = ?, email = ?, dia_chi = ?
            WHERE nha_cung_cap_id = ?
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ncc.getMaNcc());
            ps.setString(2, ncc.getTenNcc());
            ps.setString(3, ncc.getSoDienThoai());
            ps.setString(4, ncc.getEmail());
            ps.setString(5, ncc.getDiaChi());
            ps.setInt(6, ncc.getNhaCungCapId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM nha_cung_cap WHERE nha_cung_cap_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<NhaCungCap> search(String keyword) {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = """
            SELECT nha_cung_cap_id, ma_ncc, ten_ncc, so_dien_thoai, email, dia_chi
            FROM nha_cung_cap
            WHERE ma_ncc LIKE ? OR ten_ncc LIKE ? OR so_dien_thoai LIKE ?
            ORDER BY nha_cung_cap_id ASC
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existsMaNcc(String ma) {
        String sql = "SELECT COUNT(*) FROM nha_cung_cap WHERE ma_ncc = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ma);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsMaNccKhacId(String ma, int excludeId) {
        String sql = "SELECT COUNT(*) FROM nha_cung_cap WHERE ma_ncc = ? AND nha_cung_cap_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ma);
            ps.setInt(2, excludeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private NhaCungCap mapRow(ResultSet rs) throws SQLException {
        NhaCungCap ncc = new NhaCungCap();
        ncc.setNhaCungCapId(rs.getInt("nha_cung_cap_id"));
        ncc.setMaNcc(rs.getString("ma_ncc"));
        ncc.setTenNcc(rs.getString("ten_ncc"));
        ncc.setSoDienThoai(rs.getString("so_dien_thoai"));
        ncc.setEmail(rs.getString("email"));
        ncc.setDiaChi(rs.getString("dia_chi"));
        return ncc;
    }
}
