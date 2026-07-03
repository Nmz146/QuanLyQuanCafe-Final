package com.qlcafe.dao;

import com.qlcafe.model.HoaDon;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {

    public List<HoaDon> getAll() {
        List<HoaDon> list = new ArrayList<>();

        String sql = """
                SELECT hoa_don_id, ma_hoa_don, ban_id, tai_khoan_id,
                       loai_hoa_don, thoi_gian_mo, thoi_gian_thanh_toan,
                       trang_thai, tong_tien
                FROM hoa_don
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setHoaDonId(rs.getInt("hoa_don_id"));
                hd.setMaHoaDon(rs.getString("ma_hoa_don"));

                int banId = rs.getInt("ban_id");
                hd.setBanId(rs.wasNull() ? null : banId);

                hd.setTaiKhoanId(rs.getInt("tai_khoan_id"));
                hd.setLoaiHoaDon(rs.getString("loai_hoa_don"));

                Timestamp mo = rs.getTimestamp("thoi_gian_mo");
                if (mo != null) {
                    hd.setThoiGianMo(mo.toLocalDateTime());
                }

                Timestamp thanhToan = rs.getTimestamp("thoi_gian_thanh_toan");
                if (thanhToan != null) {
                    hd.setThoiGianThanhToan(thanhToan.toLocalDateTime());
                }

                hd.setTrangThai(rs.getString("trang_thai"));
                hd.setTongTien(rs.getDouble("tong_tien"));

                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public int insertAndReturnId(HoaDon hd) {
        String sql = """
                INSERT INTO hoa_don
                (ma_hoa_don, ban_id, tai_khoan_id, loai_hoa_don, trang_thai, tong_tien)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, hd.getMaHoaDon());

            if (hd.getBanId() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, hd.getBanId());
            }

            ps.setInt(3, hd.getTaiKhoanId());
            ps.setString(4, hd.getLoaiHoaDon());
            ps.setString(5, hd.getTrangThai());
            ps.setDouble(6, hd.getTongTien());

            int affected = ps.executeUpdate();

            if (affected > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    public boolean updateTongTien(int hoaDonId, double tongTien) {
        String sql = "UPDATE hoa_don SET tong_tien = ? WHERE hoa_don_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, tongTien);
            ps.setInt(2, hoaDonId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean thanhToan(int hoaDonId, double tongTien) {
        String sql = """
                UPDATE hoa_don
                SET trang_thai = N'DaThanhToan',
                    thoi_gian_thanh_toan = GETDATE(),
                    tong_tien = ?
                WHERE hoa_don_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, tongTien);
            ps.setInt(2, hoaDonId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<HoaDon> getLichSuHoaDon() {
        List<HoaDon> list = new ArrayList<>();

        String sql = """
                SELECT hoa_don_id, ma_hoa_don, ban_id, tai_khoan_id,
                       loai_hoa_don, thoi_gian_mo, thoi_gian_thanh_toan,
                       trang_thai, tong_tien
                FROM hoa_don
                WHERE trang_thai IN (N'DaThanhToan', N'DaHuy')
                ORDER BY thoi_gian_thanh_toan DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setHoaDonId(rs.getInt("hoa_don_id"));
                hd.setMaHoaDon(rs.getString("ma_hoa_don"));
                hd.setTaiKhoanId(rs.getInt("tai_khoan_id"));
                hd.setLoaiHoaDon(rs.getString("loai_hoa_don"));
                hd.setTrangThai(rs.getString("trang_thai"));
                hd.setTongTien(rs.getDouble("tong_tien"));

                Timestamp thanhToan = rs.getTimestamp("thoi_gian_thanh_toan");
                if (thanhToan != null) {
                    hd.setThoiGianThanhToan(thanhToan.toLocalDateTime());
                }

                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}