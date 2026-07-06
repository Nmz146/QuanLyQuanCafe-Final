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
}
