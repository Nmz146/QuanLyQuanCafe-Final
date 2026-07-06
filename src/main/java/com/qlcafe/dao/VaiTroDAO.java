package com.qlcafe.dao;

import com.qlcafe.model.VaiTro;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VaiTroDAO {

    public List<VaiTro> getAll() {
        List<VaiTro> list = new ArrayList<>();
        String sql = "SELECT vai_tro_id, ten_vai_tro, mo_ta FROM vai_tro";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                VaiTro vt = new VaiTro();
                vt.setVaiTroId(rs.getInt("vai_tro_id"));
                vt.setTenVaiTro(rs.getString("ten_vai_tro"));
                vt.setMoTa(rs.getString("mo_ta"));
                list.add(vt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}