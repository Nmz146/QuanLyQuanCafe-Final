package com.qlcafe.dao;

import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoaiDoUongDAO {

    public List<LoaiDoUong> getAll() {
        List<LoaiDoUong> list = new ArrayList<>();
        String sql = "SELECT loai_id, ten_loai FROM loai_do_uong ORDER BY loai_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new LoaiDoUong(
                        rs.getInt("loai_id"),
                        rs.getString("ten_loai")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(LoaiDoUong loai) {
        String sql = "INSERT INTO loai_do_uong (ten_loai) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, loai.getTenLoai());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(LoaiDoUong loai) {
        String sql = "UPDATE loai_do_uong SET ten_loai = ? WHERE loai_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, loai.getTenLoai());
            ps.setInt(2, loai.getLoaiId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM loai_do_uong WHERE loai_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public List<LoaiDoUong> search(String keyword) {
        List<LoaiDoUong> list = new ArrayList<>();
        String sql = """
            SELECT loai_id, ten_loai
            FROM loai_do_uong
            WHERE ten_loai LIKE ?
            ORDER BY loai_id ASC
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LoaiDoUong loai = new LoaiDoUong();
                    loai.setLoaiId(rs.getInt("loai_id"));
                    loai.setTenLoai(rs.getString("ten_loai"));
                    list.add(loai);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existsByName(String tenLoai) {
        String sql = "SELECT COUNT(*) FROM loai_do_uong WHERE ten_loai = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenLoai);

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

    public boolean existsByNameKhacId(String tenLoai, int excludeId) {
        String sql = "SELECT COUNT(*) FROM loai_do_uong WHERE ten_loai = ? AND loai_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenLoai);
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
}