package com.qlcafe.dao;

import com.qlcafe.model.KhachHang;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {

    public List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();

        String sql = """
            SELECT khach_hang_id, ma_khach_hang, ho_ten, so_dien_thoai, email,
                   dia_chi, ngay_dang_ky, trang_thai, ghi_chu
            FROM khach_hang
            ORDER BY khach_hang_id ASC
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(KhachHang kh) {
        String sql = """
                INSERT INTO khach_hang
                (ma_khach_hang, ho_ten, so_dien_thoai, email, dia_chi, trang_thai, ghi_chu)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getMaKhachHang());
            ps.setString(2, kh.getHoTen());
            ps.setString(3, kh.getSoDienThoai());
            ps.setString(4, kh.getEmail());
            ps.setString(5, kh.getDiaChi());
            ps.setString(6, kh.getTrangThai());
            ps.setString(7, kh.getGhiChu());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(KhachHang kh) {
        String sql = """
                UPDATE khach_hang
                SET ma_khach_hang = ?,
                    ho_ten = ?,
                    so_dien_thoai = ?,
                    email = ?,
                    dia_chi = ?,
                    trang_thai = ?,
                    ghi_chu = ?
                WHERE khach_hang_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getMaKhachHang());
            ps.setString(2, kh.getHoTen());
            ps.setString(3, kh.getSoDienThoai());
            ps.setString(4, kh.getEmail());
            ps.setString(5, kh.getDiaChi());
            ps.setString(6, kh.getTrangThai());
            ps.setString(7, kh.getGhiChu());
            ps.setInt(8, kh.getKhachHangId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int khachHangId) {
        String sql = "DELETE FROM khach_hang WHERE khach_hang_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, khachHangId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<KhachHang> search(String keyword) {
        List<KhachHang> list = new ArrayList<>();

        String sql = """
                SELECT khach_hang_id, ma_khach_hang, ho_ten, so_dien_thoai, email,
                       dia_chi, ngay_dang_ky, trang_thai, ghi_chu
                FROM khach_hang
                WHERE ma_khach_hang LIKE ?
                   OR ho_ten LIKE ?
                   OR so_dien_thoai LIKE ?
                   OR email LIKE ?
                ORDER BY khach_hang_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String likeKeyword = "%" + keyword + "%";
            ps.setString(1, likeKeyword);
            ps.setString(2, likeKeyword);
            ps.setString(3, likeKeyword);
            ps.setString(4, likeKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existsMaKhachHang(String maKhachHang) {
        String sql = "SELECT COUNT(*) FROM khach_hang WHERE ma_khach_hang = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maKhachHang);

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

    public boolean existsMaKhachHangKhacId(String maKhachHang, int excludeId) {
        String sql = "SELECT COUNT(*) FROM khach_hang WHERE ma_khach_hang = ? AND khach_hang_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maKhachHang);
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

    private KhachHang mapRow(ResultSet rs) throws SQLException {
        KhachHang kh = new KhachHang();

        kh.setKhachHangId(rs.getInt("khach_hang_id"));
        kh.setMaKhachHang(rs.getString("ma_khach_hang"));
        kh.setHoTen(rs.getString("ho_ten"));
        kh.setSoDienThoai(rs.getString("so_dien_thoai"));
        kh.setEmail(rs.getString("email"));
        kh.setDiaChi(rs.getString("dia_chi"));

        Timestamp ngayDangKy = rs.getTimestamp("ngay_dang_ky");
        if (ngayDangKy != null) {
            kh.setNgayDangKy(ngayDangKy.toLocalDateTime());
        }

        kh.setTrangThai(rs.getString("trang_thai"));
        kh.setGhiChu(rs.getString("ghi_chu"));

        return kh;
    }
}
