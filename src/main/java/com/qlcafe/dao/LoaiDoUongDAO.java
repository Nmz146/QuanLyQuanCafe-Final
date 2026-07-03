package com.qlcafe.dao;

import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoaiDoUongDAO {

    public List<LoaiDoUong> getAll() {
        List<LoaiDoUong> list = new ArrayList<>();
        String sql = "SELECT loai_id, ten_loai FROM loai_do_uong";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LoaiDoUong loai = new LoaiDoUong();
                loai.setLoaiId(rs.getInt("loai_id"));
                loai.setTenLoai(rs.getString("ten_loai"));
                list.add(loai);
            }

        } catch (Exception e) {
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

        } catch (Exception e) {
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

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int loaiId) {
        String sql = "DELETE FROM loai_do_uong WHERE loai_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, loaiId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
