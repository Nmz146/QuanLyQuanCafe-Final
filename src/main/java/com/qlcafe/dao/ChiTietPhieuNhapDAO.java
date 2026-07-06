package com.qlcafe.dao;

import com.qlcafe.model.ChiTietPhieuNhap;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChiTietPhieuNhapDAO {

    public List<ChiTietPhieuNhap> getByPhieuNhapId(int phieuNhapId) {
        List<ChiTietPhieuNhap> list = new ArrayList<>();

        String sql = """
                SELECT ctpn.chi_tiet_phieu_nhap_id, ctpn.phieu_nhap_id, ctpn.nguyen_lieu_id,
                       ctpn.so_luong, ctpn.don_gia, ctpn.thanh_tien,
                       nl.ten_nguyen_lieu, nl.don_vi_tinh
                FROM chi_tiet_phieu_nhap ctpn
                JOIN nguyen_lieu nl ON ctpn.nguyen_lieu_id = nl.nguyen_lieu_id
                WHERE ctpn.phieu_nhap_id = ?
                ORDER BY ctpn.chi_tiet_phieu_nhap_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, phieuNhapId);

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

    public boolean insert(ChiTietPhieuNhap ct) {
        String sql = """
                INSERT INTO chi_tiet_phieu_nhap (phieu_nhap_id, nguyen_lieu_id, so_luong, don_gia, thanh_tien)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ct.getPhieuNhapId());
            ps.setInt(2, ct.getNguyenLieuId());
            ps.setDouble(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());
            ps.setDouble(5, ct.getThanhTien());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private ChiTietPhieuNhap map(ResultSet rs) throws SQLException {
        ChiTietPhieuNhap ct = new ChiTietPhieuNhap();
        ct.setChiTietPhieuNhapId(rs.getInt("chi_tiet_phieu_nhap_id"));
        ct.setPhieuNhapId(rs.getInt("phieu_nhap_id"));
        ct.setNguyenLieuId(rs.getInt("nguyen_lieu_id"));
        ct.setSoLuong(rs.getDouble("so_luong"));
        ct.setDonGia(rs.getDouble("don_gia"));
        ct.setThanhTien(rs.getDouble("thanh_tien"));
        ct.setTenNguyenLieu(rs.getString("ten_nguyen_lieu"));
        ct.setDonViTinh(rs.getString("don_vi_tinh"));
        return ct;
    }
}
