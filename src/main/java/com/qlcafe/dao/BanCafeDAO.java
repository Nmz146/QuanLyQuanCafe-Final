package com.qlcafe.dao;

import com.qlcafe.model.BanCafe;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BanCafeDAO {

    public List<BanCafe> getAll() {
        List<BanCafe> list = new ArrayList<>();
        String sql = "SELECT ban_id, ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai FROM ban_cafe";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BanCafe ban = new BanCafe();
                ban.setBanId(rs.getInt("ban_id"));
                ban.setMaBan(rs.getString("ma_ban"));
                ban.setTenBan(rs.getString("ten_ban"));
                ban.setKhuVuc(rs.getString("khu_vuc"));
                ban.setSucChua(rs.getInt("suc_chua"));
                ban.setTrangThai(rs.getString("trang_thai"));
                list.add(ban);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(BanCafe ban) {
        String sql = """
                INSERT INTO ban_cafe
                (ma_ban, ten_ban, khu_vuc, suc_chua, trang_thai)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ban.getMaBan());
            ps.setString(2, ban.getTenBan());
            ps.setString(3, ban.getKhuVuc());
            ps.setInt(4, ban.getSucChua());
            ps.setString(5, ban.getTrangThai());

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
}