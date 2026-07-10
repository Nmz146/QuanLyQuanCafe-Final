package com.qlcafe.dao;

import com.qlcafe.model.CaLam;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaLamDAO {

    public List<CaLam> getAll() {
        List<CaLam> list = new ArrayList<>();
        String sql = "SELECT ca_lam_id, ten_ca, gio_bat_dau, gio_ket_thuc FROM ca_lam ORDER BY gio_bat_dau ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                CaLam ca = new CaLam();
                ca.setCaLamId(rs.getInt("ca_lam_id"));
                ca.setTenCa(rs.getString("ten_ca"));
                ca.setGioBatDau(rs.getTime("gio_bat_dau").toLocalTime());
                ca.setGioKetThuc(rs.getTime("gio_ket_thuc").toLocalTime());
                list.add(ca);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(CaLam ca) {
        String sql = "INSERT INTO ca_lam (ten_ca, gio_bat_dau, gio_ket_thuc) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ca.getTenCa());
            ps.setTime(2, Time.valueOf(ca.getGioBatDau()));
            ps.setTime(3, Time.valueOf(ca.getGioKetThuc()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(CaLam ca) {
        String sql = "UPDATE ca_lam SET ten_ca = ?, gio_bat_dau = ?, gio_ket_thuc = ? WHERE ca_lam_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ca.getTenCa());
            ps.setTime(2, Time.valueOf(ca.getGioBatDau()));
            ps.setTime(3, Time.valueOf(ca.getGioKetThuc()));
            ps.setInt(4, ca.getCaLamId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int caLamId) {
        String sql = "DELETE FROM ca_lam WHERE ca_lam_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, caLamId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean existsTenCa(String tenCa) {
        String sql = "SELECT COUNT(*) FROM ca_lam WHERE ten_ca = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenCa);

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

    public boolean existsTenCaKhacId(String tenCa, int excludeId) {
        String sql = "SELECT COUNT(*) FROM ca_lam WHERE ten_ca = ? AND ca_lam_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tenCa);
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
