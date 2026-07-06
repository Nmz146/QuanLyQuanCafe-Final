package com.qlcafe.dao;

import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDonDAO {

    public List<ChiTietHoaDon> getByHoaDonId(int hoaDonId) {
        List<ChiTietHoaDon> list = new ArrayList<>();

        String sql = """
                SELECT chi_tiet_id, hoa_don_id, do_uong_id,
                       so_luong, don_gia, thanh_tien
                FROM chi_tiet_hoa_don
                WHERE hoa_don_id = ?
                ORDER BY chi_tiet_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hoaDonId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(ChiTietHoaDon ct) {
        String sql = """
                INSERT INTO chi_tiet_hoa_don
                (hoa_don_id, do_uong_id, so_luong, don_gia, thanh_tien)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ct.getHoaDonId());
            ps.setInt(2, ct.getDoUongId());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());
            ps.setDouble(5, ct.getThanhTien());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int chiTietId) {
        String sql = "DELETE FROM chi_tiet_hoa_don WHERE chi_tiet_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, chiTietId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteByHoaDonId(int hoaDonId) {
        String sql = "DELETE FROM chi_tiet_hoa_don WHERE hoa_don_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hoaDonId);
            return ps.executeUpdate() >= 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private ChiTietHoaDon mapResultSet(ResultSet rs) throws SQLException {
        ChiTietHoaDon ct = new ChiTietHoaDon();

        ct.setChiTietId(rs.getInt("chi_tiet_id"));
        ct.setHoaDonId(rs.getInt("hoa_don_id"));
        ct.setDoUongId(rs.getInt("do_uong_id"));
        ct.setSoLuong(rs.getInt("so_luong"));
        ct.setDonGia(rs.getDouble("don_gia"));
        ct.setThanhTien(rs.getDouble("thanh_tien"));

        return ct;
    }
}