package com.qlcafe.dao;

import com.qlcafe.model.DoUong;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoUongDAO {

    public List<DoUong> getAll() {
        List<DoUong> list = new ArrayList<>();

        String sql = """
            SELECT d.do_uong_id, d.ma_mon, d.ten_mon, d.loai_id, l.ten_loai,
                   d.don_gia, d.don_vi_tinh, d.mo_ta, d.trang_thai,
                   d.created_at, d.updated_at
            FROM do_uong d
            JOIN loai_do_uong l ON d.loai_id = l.loai_id
            ORDER BY d.do_uong_id ASC
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DoUong du = new DoUong();

                du.setDoUongId(rs.getInt("do_uong_id"));
                du.setMaMon(rs.getString("ma_mon"));
                du.setTenMon(rs.getString("ten_mon"));
                du.setLoaiId(rs.getInt("loai_id"));
                du.setTenLoai(rs.getString("ten_loai"));
                du.setDonGia(rs.getDouble("don_gia"));
                du.setDonViTinh(rs.getString("don_vi_tinh"));
                du.setMoTa(rs.getString("mo_ta"));
                du.setTrangThai(rs.getString("trang_thai"));

                Timestamp created = rs.getTimestamp("created_at");
                Timestamp updated = rs.getTimestamp("updated_at");

                if (created != null) {
                    du.setCreatedAt(created.toLocalDateTime());
                }

                if (updated != null) {
                    du.setUpdatedAt(updated.toLocalDateTime());
                }

                list.add(du);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    public boolean insert(DoUong du) {
        String sql = """
                INSERT INTO do_uong
                (ma_mon, ten_mon, loai_id, don_gia, don_vi_tinh, mo_ta, trang_thai)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, du.getMaMon());
            ps.setString(2, du.getTenMon());
            ps.setInt(3, du.getLoaiId());
            ps.setDouble(4, du.getDonGia());
            ps.setString(5, du.getDonViTinh());
            ps.setString(6, du.getMoTa());
            ps.setString(7, du.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(DoUong du) {
        String sql = """
                UPDATE do_uong
                SET ma_mon = ?,
                    ten_mon = ?,
                    loai_id = ?,
                    don_gia = ?,
                    don_vi_tinh = ?,
                    mo_ta = ?,
                    trang_thai = ?,
                    updated_at = GETDATE()
                WHERE do_uong_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, du.getMaMon());
            ps.setString(2, du.getTenMon());
            ps.setInt(3, du.getLoaiId());
            ps.setDouble(4, du.getDonGia());
            ps.setString(5, du.getDonViTinh());
            ps.setString(6, du.getMoTa());
            ps.setString(7, du.getTrangThai());
            ps.setInt(8, du.getDoUongId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int doUongId) {
        String sql = "DELETE FROM do_uong WHERE do_uong_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, doUongId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

public List<DoUong> searchByName(String keyword) {
    List<DoUong> list = new ArrayList<>();

    String sql = """
            SELECT d.do_uong_id, d.ma_mon, d.ten_mon, d.loai_id, l.ten_loai,
                   d.don_gia, d.don_vi_tinh, d.mo_ta, d.trang_thai,
                   d.created_at, d.updated_at
            FROM do_uong d
            JOIN loai_do_uong l ON d.loai_id = l.loai_id
            WHERE d.ten_mon LIKE ?
            ORDER BY d.do_uong_id ASC
            """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DoUong du = new DoUong();

                du.setDoUongId(rs.getInt("do_uong_id"));
                du.setMaMon(rs.getString("ma_mon"));
                du.setTenMon(rs.getString("ten_mon"));
                du.setLoaiId(rs.getInt("loai_id"));
                du.setTenLoai(rs.getString("ten_loai"));
                du.setDonGia(rs.getDouble("don_gia"));
                du.setDonViTinh(rs.getString("don_vi_tinh"));
                du.setMoTa(rs.getString("mo_ta"));
                du.setTrangThai(rs.getString("trang_thai"));

                Timestamp created = rs.getTimestamp("created_at");
                Timestamp updated = rs.getTimestamp("updated_at");

                if (created != null) {
                    du.setCreatedAt(created.toLocalDateTime());
                }

                if (updated != null) {
                    du.setUpdatedAt(updated.toLocalDateTime());
                }

                list.add(du);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public boolean existsMaMon(String maMon) {
    String sql = "SELECT COUNT(*) FROM do_uong WHERE ma_mon = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, maMon);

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

public boolean existsMaMonKhacId(String maMon, int excludeId) {
    String sql = "SELECT COUNT(*) FROM do_uong WHERE ma_mon = ? AND do_uong_id <> ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, maMon);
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