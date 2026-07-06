package com.qlcafe.dao;

import com.qlcafe.model.NguyenLieu;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NguyenLieuDAO {

    /** Tính trạng thái tồn kho từ số lượng tồn và mức cảnh báo (trường dẫn xuất, không cho người dùng chọn tay). */
    private String tinhTrangThai(double soLuongTon, double mucCanhBao) {
        if (soLuongTon <= 0) {
            return "HetHang";
        } else if (soLuongTon <= mucCanhBao) {
            return "SapHet";
        } else {
            return "ConHang";
        }
    }

    public List<NguyenLieu> getAll() {
        List<NguyenLieu> list = new ArrayList<>();

        String sql = """
                SELECT nguyen_lieu_id, ma_nguyen_lieu, ten_nguyen_lieu, don_vi_tinh,
                       so_luong_ton, muc_canh_bao, gia_nhap_gan_nhat, trang_thai
                FROM nguyen_lieu
                ORDER BY nguyen_lieu_id ASC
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

    public NguyenLieu getById(int id) {
        String sql = """
                SELECT nguyen_lieu_id, ma_nguyen_lieu, ten_nguyen_lieu, don_vi_tinh,
                       so_luong_ton, muc_canh_bao, gia_nhap_gan_nhat, trang_thai
                FROM nguyen_lieu
                WHERE nguyen_lieu_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean insert(NguyenLieu nl) {
        String trangThai = tinhTrangThai(nl.getSoLuongTon(), nl.getMucCanhBao());
        nl.setTrangThai(trangThai);

        String sql = """
                INSERT INTO nguyen_lieu
                (ma_nguyen_lieu, ten_nguyen_lieu, don_vi_tinh, so_luong_ton, muc_canh_bao, gia_nhap_gan_nhat, trang_thai)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nl.getMaNguyenLieu());
            ps.setString(2, nl.getTenNguyenLieu());
            ps.setString(3, nl.getDonViTinh());
            ps.setDouble(4, nl.getSoLuongTon());
            ps.setDouble(5, nl.getMucCanhBao());
            ps.setDouble(6, nl.getGiaNhapGanNhat());
            ps.setString(7, trangThai);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(NguyenLieu nl) {
        String trangThai = tinhTrangThai(nl.getSoLuongTon(), nl.getMucCanhBao());
        nl.setTrangThai(trangThai);

        String sql = """
                UPDATE nguyen_lieu
                SET ma_nguyen_lieu = ?,
                    ten_nguyen_lieu = ?,
                    don_vi_tinh = ?,
                    so_luong_ton = ?,
                    muc_canh_bao = ?,
                    gia_nhap_gan_nhat = ?,
                    trang_thai = ?
                WHERE nguyen_lieu_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nl.getMaNguyenLieu());
            ps.setString(2, nl.getTenNguyenLieu());
            ps.setString(3, nl.getDonViTinh());
            ps.setDouble(4, nl.getSoLuongTon());
            ps.setDouble(5, nl.getMucCanhBao());
            ps.setDouble(6, nl.getGiaNhapGanNhat());
            ps.setString(7, trangThai);
            ps.setInt(8, nl.getNguyenLieuId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int nguyenLieuId) {
        String sql = "DELETE FROM nguyen_lieu WHERE nguyen_lieu_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nguyenLieuId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<NguyenLieu> search(String keyword) {
        List<NguyenLieu> list = new ArrayList<>();

        String sql = """
                SELECT nguyen_lieu_id, ma_nguyen_lieu, ten_nguyen_lieu, don_vi_tinh,
                       so_luong_ton, muc_canh_bao, gia_nhap_gan_nhat, trang_thai
                FROM nguyen_lieu
                WHERE ma_nguyen_lieu LIKE ? OR ten_nguyen_lieu LIKE ?
                ORDER BY nguyen_lieu_id ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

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

    public boolean existsMaNguyenLieu(String ma) {
        String sql = "SELECT COUNT(*) FROM nguyen_lieu WHERE ma_nguyen_lieu = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ma);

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

    public boolean existsMaNguyenLieuKhacId(String ma, int excludeId) {
        String sql = "SELECT COUNT(*) FROM nguyen_lieu WHERE ma_nguyen_lieu = ? AND nguyen_lieu_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ma);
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

    /**
     * Dùng cho nghiệp vụ nhập hàng (phiếu nhập) sau này: cộng thêm số lượng tồn kho,
     * cập nhật giá nhập gần nhất, và tính lại trạng thái ngay trong câu lệnh SQL
     * dựa trên tổng số lượng mới.
     */
    public boolean congThemSoLuongTon(int nguyenLieuId, double soLuongThem, double giaNhapMoi) {
        String sql = """
                UPDATE nguyen_lieu
                SET so_luong_ton = so_luong_ton + ?,
                    gia_nhap_gan_nhat = ?,
                    trang_thai = CASE
                        WHEN (so_luong_ton + ?) <= 0 THEN N'HetHang'
                        WHEN (so_luong_ton + ?) <= muc_canh_bao THEN N'SapHet'
                        ELSE N'ConHang'
                    END
                WHERE nguyen_lieu_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, soLuongThem);
            ps.setDouble(2, giaNhapMoi);
            ps.setDouble(3, soLuongThem);
            ps.setDouble(4, soLuongThem);
            ps.setInt(5, nguyenLieuId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Điều chỉnh tồn kho theo delta (dương khi nhập thêm/hoàn tác xóa, âm khi hủy phiếu nhập)
     * mà KHÔNG đổi giá nhập gần nhất - dùng khi xóa phiếu nhập để trả lại tồn kho đúng như trước
     * khi phiếu đó được lưu.
     */
    public boolean dieuChinhSoLuongTon(int nguyenLieuId, double delta) {
        String sql = """
                UPDATE nguyen_lieu
                SET so_luong_ton = so_luong_ton + ?,
                    trang_thai = CASE
                        WHEN (so_luong_ton + ?) <= 0 THEN N'HetHang'
                        WHEN (so_luong_ton + ?) <= muc_canh_bao THEN N'SapHet'
                        ELSE N'ConHang'
                    END
                WHERE nguyen_lieu_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, delta);
            ps.setDouble(2, delta);
            ps.setDouble(3, delta);
            ps.setInt(4, nguyenLieuId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private NguyenLieu mapRow(ResultSet rs) throws SQLException {
        NguyenLieu nl = new NguyenLieu();

        nl.setNguyenLieuId(rs.getInt("nguyen_lieu_id"));
        nl.setMaNguyenLieu(rs.getString("ma_nguyen_lieu"));
        nl.setTenNguyenLieu(rs.getString("ten_nguyen_lieu"));
        nl.setDonViTinh(rs.getString("don_vi_tinh"));
        nl.setSoLuongTon(rs.getDouble("so_luong_ton"));
        nl.setMucCanhBao(rs.getDouble("muc_canh_bao"));
        nl.setGiaNhapGanNhat(rs.getDouble("gia_nhap_gan_nhat"));
        nl.setTrangThai(rs.getString("trang_thai"));

        return nl;
    }
}
