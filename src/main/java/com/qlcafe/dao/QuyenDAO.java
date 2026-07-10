package com.qlcafe.dao;

import com.qlcafe.model.Quyen;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuyenDAO {

    /** Toàn bộ danh mục quyền, sắp theo nhóm rồi theo tên để hiển thị checkbox ổn định. */
    public List<Quyen> getAll() {
        List<Quyen> list = new ArrayList<>();
        String sql = "SELECT quyen_id, ma_quyen, ten_quyen, nhom_quyen, mo_ta FROM quyen ORDER BY nhom_quyen ASC, quyen_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /** Danh sách quyền (đầy đủ thông tin) đã được gán cho 1 vai trò. */
    public List<Quyen> getByVaiTroId(int vaiTroId) {
        List<Quyen> list = new ArrayList<>();

        String sql = """
                SELECT q.quyen_id, q.ma_quyen, q.ten_quyen, q.nhom_quyen, q.mo_ta
                FROM quyen q
                JOIN vai_tro_quyen vtq ON q.quyen_id = vtq.quyen_id
                WHERE vtq.vai_tro_id = ?
                ORDER BY q.nhom_quyen ASC, q.quyen_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vaiTroId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /** Tập hợp mã quyền (String) đã được gán cho 1 vai trò - dùng để nạp vào Session lúc đăng nhập. */
    public Set<String> getMaQuyenByVaiTroId(int vaiTroId) {
        Set<String> maQuyenSet = new HashSet<>();

        String sql = """
                SELECT q.ma_quyen
                FROM quyen q
                JOIN vai_tro_quyen vtq ON q.quyen_id = vtq.quyen_id
                WHERE vtq.vai_tro_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vaiTroId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    maQuyenSet.add(rs.getString("ma_quyen"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return maQuyenSet;
    }

    private Quyen map(ResultSet rs) throws SQLException {
        Quyen q = new Quyen();
        q.setQuyenId(rs.getInt("quyen_id"));
        q.setMaQuyen(rs.getString("ma_quyen"));
        q.setTenQuyen(rs.getString("ten_quyen"));
        q.setNhomQuyen(rs.getString("nhom_quyen"));
        q.setMoTa(rs.getString("mo_ta"));
        return q;
    }
}
