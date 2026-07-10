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
                ORDER BY nhan_vien_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(NhanVien nv) {

        String sql = """
                INSERT INTO nhan_vien
                (ma_nv, ho_ten, gioi_tinh, ngay_sinh,
                 so_dien_thoai, email, dia_chi,
                 chuc_vu, ngay_vao_lam, trang_thai)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNv());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getGioiTinh());

            if (nv.getNgaySinh() != null)
                ps.setDate(4, Date.valueOf(nv.getNgaySinh()));
            else
                ps.setNull(4, Types.DATE);

            ps.setString(5, nv.getSoDienThoai());
            ps.setString(6, nv.getEmail());
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getChucVu());

            if (nv.getNgayVaoLam() != null)
                ps.setDate(9, Date.valueOf(nv.getNgayVaoLam()));
            else
                ps.setNull(9, Types.DATE);

            ps.setString(10, nv.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(NhanVien nv) {

        String sql = """
                UPDATE nhan_vien
                SET ma_nv=?,
                    ho_ten=?,
                    gioi_tinh=?,
                    ngay_sinh=?,
                    so_dien_thoai=?,
                    email=?,
                    dia_chi=?,
                    chuc_vu=?,
                    ngay_vao_lam=?,
                    trang_thai=?
                WHERE nhan_vien_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNv());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getGioiTinh());

            if (nv.getNgaySinh() != null)
                ps.setDate(4, Date.valueOf(nv.getNgaySinh()));
            else
                ps.setNull(4, Types.DATE);

            ps.setString(5, nv.getSoDienThoai());
            ps.setString(6, nv.getEmail());
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getChucVu());

            if (nv.getNgayVaoLam() != null)
                ps.setDate(9, Date.valueOf(nv.getNgayVaoLam()));
            else
                ps.setNull(9, Types.DATE);

            ps.setString(10, nv.getTrangThai());
            ps.setInt(11, nv.getNhanVienId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int nhanVienId) {

        String sql = "DELETE FROM nhan_vien WHERE nhan_vien_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nhanVienId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<NhanVien> search(String keyword) {

        List<NhanVien> list = new ArrayList<>();

        String sql = """
                SELECT nhan_vien_id, ma_nv, ho_ten, gioi_tinh, ngay_sinh,
                       so_dien_thoai, email, dia_chi, chuc_vu,
                       ngay_vao_lam, trang_thai
                FROM nhan_vien
                WHERE ma_nv LIKE ?
                   OR ho_ten LIKE ?
                   OR so_dien_thoai LIKE ?
                ORDER BY nhan_vien_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean existsMaNv(String maNv) {

        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE ma_nv=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNv);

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

    public boolean existsMaNvKhacId(String maNv, int excludeId) {

        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE ma_nv=? AND nhan_vien_id<>?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNv);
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

    public boolean existsEmail(String email, int excludeId) {
        if (email == null || email.isEmpty()) return false;

        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE email=? AND nhan_vien_id<>?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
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

    public boolean existsSoDienThoai(String soDienThoai, int excludeId) {
        if (soDienThoai == null || soDienThoai.isEmpty()) return false;

        String sql = "SELECT COUNT(*) FROM nhan_vien WHERE so_dien_thoai=? AND nhan_vien_id<>?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, soDienThoai);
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

    private NhanVien mapResultSet(ResultSet rs) throws SQLException {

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

        return nv;
    }
}