package com.qlcafe.dao;

import com.qlcafe.model.PhieuNhap;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhieuNhapDAO {

    private static final String SELECT_CHUNG = """
            SELECT pn.phieu_nhap_id, pn.ma_phieu_nhap, pn.nha_cung_cap_id, pn.nhan_vien_id,
                   pn.ngay_nhap, pn.tong_tien,
                   ncc.ten_ncc, nv.ho_ten AS ten_nhan_vien
            FROM phieu_nhap pn
            JOIN nha_cung_cap ncc ON pn.nha_cung_cap_id = ncc.nha_cung_cap_id
            JOIN nhan_vien nv ON pn.nhan_vien_id = nv.nhan_vien_id
            """;

    public List<PhieuNhap> getAll() {
        List<PhieuNhap> list = new ArrayList<>();
        String sql = SELECT_CHUNG + " ORDER BY pn.ngay_nhap DESC";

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

    /** Tạo phiếu nhập mới và trả về id sinh ra (dùng để lưu các dòng chi tiết đi kèm). */
    public int insertAndReturnId(PhieuNhap pn) {
        String sql = """
                INSERT INTO phieu_nhap (ma_phieu_nhap, nha_cung_cap_id, nhan_vien_id, tong_tien)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pn.getMaPhieuNhap());
            ps.setInt(2, pn.getNhaCungCapId());
            ps.setInt(3, pn.getNhanVienId());
            ps.setDouble(4, pn.getTongTien());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    public boolean delete(int phieuNhapId) {
        String sql = "DELETE FROM phieu_nhap WHERE phieu_nhap_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, phieuNhapId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<PhieuNhap> search(String keyword) {
        List<PhieuNhap> list = new ArrayList<>();
        String sql = SELECT_CHUNG + " WHERE pn.ma_phieu_nhap LIKE ? OR ncc.ten_ncc LIKE ? ORDER BY pn.ngay_nhap DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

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

    private PhieuNhap map(ResultSet rs) throws SQLException {
        PhieuNhap pn = new PhieuNhap();
        pn.setPhieuNhapId(rs.getInt("phieu_nhap_id"));
        pn.setMaPhieuNhap(rs.getString("ma_phieu_nhap"));
        pn.setNhaCungCapId(rs.getInt("nha_cung_cap_id"));
        pn.setNhanVienId(rs.getInt("nhan_vien_id"));

        Timestamp ngayNhap = rs.getTimestamp("ngay_nhap");
        if (ngayNhap != null) {
            pn.setNgayNhap(ngayNhap.toLocalDateTime());
        }

        pn.setTongTien(rs.getDouble("tong_tien"));
        pn.setTenNcc(rs.getString("ten_ncc"));
        pn.setTenNhanVien(rs.getString("ten_nhan_vien"));

        return pn;
    }
}
