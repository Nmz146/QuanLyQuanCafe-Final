package com.qlcafe.dao;

import com.qlcafe.model.BanCafe;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BanCafeDAO {

    public List<BanCafe> getAll() {
        List<BanCafe> list = new ArrayList<>();

        String sql = """
                SELECT ban_id, ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai, vi_tri_x, vi_tri_y
                FROM ban_cafe
                ORDER BY ban_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToBanCafe(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(BanCafe ban) {
        String sql = """
                INSERT INTO ban_cafe
                (ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai, vi_tri_x, vi_tri_y)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ban.getMaBan());
            ps.setString(2, ban.getTenBan());
            ps.setString(3, ban.getKhuVuc());
            ps.setInt(4, ban.getSucChua());
            ps.setString(5, ban.getTrangThai());
            ps.setInt(6, ban.getViTriX());
            ps.setInt(7, ban.getViTriY());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(BanCafe ban) {
        String sql = """
                UPDATE ban_cafe
                SET ma_ban = ?,
                    ten_ban = ?,
                    khu_vuc = ?,
                    suc_chua = ?,
                    trang_thai = ?
                WHERE ban_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ban.getMaBan());
            ps.setString(2, ban.getTenBan());
            ps.setString(3, ban.getKhuVuc());
            ps.setInt(4, ban.getSucChua());
            ps.setString(5, ban.getTrangThai());
            ps.setInt(6, ban.getBanId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int banId) {
        String sql = "DELETE FROM ban_cafe WHERE ban_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, banId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateTrangThai(int banId, String trangThai) {
        String sql = "UPDATE ban_cafe SET trang_thai = ? WHERE ban_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trangThai);
            ps.setInt(2, banId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateViTri(int banId, int viTriX, int viTriY) {
        String sql = "UPDATE ban_cafe SET vi_tri_x = ?, vi_tri_y = ? WHERE ban_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, viTriX);
            ps.setInt(2, viTriY);
            ps.setInt(3, banId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsMaBan(String maBan) {
        String sql = "SELECT COUNT(*) FROM ban_cafe WHERE ma_ban = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maBan);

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

    public boolean existsMaBanKhacId(String maBan, int excludeId) {
        String sql = "SELECT COUNT(*) FROM ban_cafe WHERE ma_ban = ? AND ban_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maBan);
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

    public List<BanCafe> search(String keyword) {
        List<BanCafe> list = new ArrayList<>();

        String sql = """
                SELECT ban_id, ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai, vi_tri_x, vi_tri_y
                FROM ban_cafe
                WHERE ma_ban LIKE ? OR ten_ban LIKE ? OR khu_vuc LIKE ?
                ORDER BY ban_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToBanCafe(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private BanCafe mapResultSetToBanCafe(ResultSet rs) throws SQLException {
        BanCafe ban = new BanCafe();

        ban.setBanId(rs.getInt("ban_id"));
        ban.setMaBan(rs.getString("ma_ban"));
        ban.setTenBan(rs.getString("ten_ban"));
        ban.setKhuVuc(rs.getString("khu_vuc"));
        ban.setSucChua(rs.getInt("suc_chua"));
        ban.setTrangThai(rs.getString("trang_thai"));
        ban.setViTriX(rs.getInt("vi_tri_x"));
        ban.setViTriY(rs.getInt("vi_tri_y"));

        return ban;
    }
}