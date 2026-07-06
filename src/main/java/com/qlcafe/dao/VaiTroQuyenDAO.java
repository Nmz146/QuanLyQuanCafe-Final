package com.qlcafe.dao;

import com.qlcafe.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class VaiTroQuyenDAO {

    public boolean deleteByVaiTroId(int vaiTroId) {
        String sql = "DELETE FROM vai_tro_quyen WHERE vai_tro_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vaiTroId);
            return ps.executeUpdate() >= 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean insertBatch(int vaiTroId, List<Integer> quyenIds) {
        if (quyenIds.isEmpty()) {
            return true;
        }

        String sql = "INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (Integer quyenId : quyenIds) {
                ps.setInt(1, vaiTroId);
                ps.setInt(2, quyenId);
                ps.addBatch();
            }

            ps.executeBatch();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Thay toàn bộ quyền của 1 vai trò bằng danh sách quyenIds mới (xóa hết rồi chèn lại
     * trong cùng 1 transaction - hoặc lưu đầy đủ, hoặc không đổi gì nếu có lỗi).
     */
    public boolean updatePermissions(int vaiTroId, List<Integer> quyenIds) {
        String sqlDelete = "DELETE FROM vai_tro_quyen WHERE vai_tro_id = ?";
        String sqlInsert = "INSERT INTO vai_tro_quyen (vai_tro_id, quyen_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psDelete = conn.prepareStatement(sqlDelete)) {
                psDelete.setInt(1, vaiTroId);
                psDelete.executeUpdate();
            }

            if (!quyenIds.isEmpty()) {
                try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                    for (Integer quyenId : quyenIds) {
                        psInsert.setInt(1, vaiTroId);
                        psInsert.setInt(2, quyenId);
                        psInsert.addBatch();
                    }
                    psInsert.executeBatch();
                }
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
