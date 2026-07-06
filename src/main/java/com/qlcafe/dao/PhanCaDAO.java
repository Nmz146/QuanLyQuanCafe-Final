package com.qlcafe.dao;

import com.qlcafe.model.PhanCa;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PhanCaDAO {

    private static final String SELECT_CHUNG = """
            SELECT pc.phan_ca_id, pc.nhan_vien_id, pc.ca_lam_id, pc.ngay_lam, pc.ghi_chu,
                   nv.ho_ten AS ten_nhan_vien, cl.ten_ca AS ten_ca
            FROM phan_ca pc
            JOIN nhan_vien nv ON pc.nhan_vien_id = nv.nhan_vien_id
            JOIN ca_lam cl ON pc.ca_lam_id = cl.ca_lam_id
            """;

    public List<PhanCa> getAll() {
        List<PhanCa> list = new ArrayList<>();
        String sql = SELECT_CHUNG + " ORDER BY pc.ngay_lam DESC, cl.gio_bat_dau ASC";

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

    public List<PhanCa> getTheoNhanVien(int nhanVienId) {
        List<PhanCa> list = new ArrayList<>();
        String sql = SELECT_CHUNG + " WHERE pc.nhan_vien_id = ? ORDER BY pc.ngay_lam DESC, cl.gio_bat_dau ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);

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

    /**
     * Danh sách nhân viên đang trong ca làm việc tại thời điểm hiện tại (dùng cho khu vực
     * "Nhân viên đang phục vụ" hiển thị thời gian thực trên Sơ đồ bàn).
     */
    public List<PhanCa> getDangTrongCaHomNay() {
        List<PhanCa> list = new ArrayList<>();
        String sql = SELECT_CHUNG + """
                 WHERE pc.ngay_lam = CAST(GETDATE() AS DATE)
                   AND CAST(GETDATE() AS TIME) BETWEEN cl.gio_bat_dau AND cl.gio_ket_thuc
                 ORDER BY cl.gio_bat_dau ASC
                """;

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

    public boolean insert(int nhanVienId, int caLamId, LocalDate ngayLam, String ghiChu) {
        String sql = "INSERT INTO phan_ca (nhan_vien_id, ca_lam_id, ngay_lam, ghi_chu) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);
            ps.setInt(2, caLamId);
            ps.setDate(3, Date.valueOf(ngayLam));
            ps.setString(4, ghiChu);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int phanCaId) {
        String sql = "DELETE FROM phan_ca WHERE phan_ca_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, phanCaId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private PhanCa map(ResultSet rs) throws SQLException {
        PhanCa pc = new PhanCa();
        pc.setPhanCaId(rs.getInt("phan_ca_id"));
        pc.setNhanVienId(rs.getInt("nhan_vien_id"));
        pc.setCaLamId(rs.getInt("ca_lam_id"));
        pc.setNgayLam(rs.getDate("ngay_lam").toLocalDate());
        pc.setGhiChu(rs.getString("ghi_chu"));
        pc.setTenNhanVien(rs.getString("ten_nhan_vien"));
        pc.setTenCa(rs.getString("ten_ca"));
        return pc;
    }
}
