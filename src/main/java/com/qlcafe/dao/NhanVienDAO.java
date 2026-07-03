package com.qlcafe.dao;

import com.qlcafe.model.NhanVien;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    public List<NhanVien> getAll() {
        List<NhanVien> list = new ArrayList<>();

        String sql = """
                SELECT nhan_vien_id, ma_nv, ho_ten, gioi_tinh, ngay_sinh,
                       so_dien_thoai, email, dia_chi, chuc_vu,
                       ngay_vao_lam, trang_thai
                FROM nhan_vien
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setNhanVienId(rs.getInt("nhan_vien_id"));
                nv.setMaNv(rs.getString("ma_nv"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setGioiTinh(rs.getString("gioi_tinh"));

                Date ngaySinh = rs.getDate("ngay_sinh");
                if (ngaySinh != null) {
                    nv.setNgaySinh(ngaySinh.toLocalDate());
                }

                nv.setSoDienThoai(rs.getString("so_dien_thoai"));
                nv.setEmail(rs.getString("email"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setChucVu(rs.getString("chuc_vu"));

                Date ngayVaoLam = rs.getDate("ngay_vao_lam");
                if (ngayVaoLam != null) {
                    nv.setNgayVaoLam(ngayVaoLam.toLocalDate());
                }

                nv.setTrangThai(rs.getString("trang_thai"));
                list.add(nv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(NhanVien nv) {
        String sql = """
                INSERT INTO nhan_vien
                (ma_nv, ho_ten, gioi_tinh, so_dien_thoai, email, chuc_vu, trang_thai)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNv());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getGioiTinh());
            ps.setString(4, nv.getSoDienThoai());
            ps.setString(5, nv.getEmail());
            ps.setString(6, nv.getChucVu());
            ps.setString(7, nv.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(NhanVien nv) {
        String sql = """
                UPDATE nhan_vien
                SET ma_nv = ?,
                    ho_ten = ?,
                    gioi_tinh = ?,
                    so_dien_thoai = ?,
                    email = ?,
                    chuc_vu = ?,
                    trang_thai = ?
                WHERE nhan_vien_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNv());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getGioiTinh());
            ps.setString(4, nv.getSoDienThoai());
            ps.setString(5, nv.getEmail());
            ps.setString(6, nv.getChucVu());
            ps.setString(7, nv.getTrangThai());
            ps.setInt(8, nv.getNhanVienId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int nhanVienId) {
        String sql = "DELETE FROM nhan_vien WHERE nhan_vien_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}