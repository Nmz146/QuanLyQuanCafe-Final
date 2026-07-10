package com.qlcafe.dao;

import com.qlcafe.model.DatBan;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatBanDAO {

    public List<DatBan> getAll() {
        List<DatBan> list = new ArrayList<>();

        String sql = """
                SELECT dat_ban_id, ban_id, ten_khach, so_dien_thoai, thoi_gian_dat,
                       so_nguoi, ghi_chu, trang_thai
                FROM dat_ban
                ORDER BY thoi_gian_dat DESC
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

    public List<DatBan> getByBanId(int banId) {
        List<DatBan> list = new ArrayList<>();

        String sql = """
                SELECT dat_ban_id, ban_id, ten_khach, so_dien_thoai, thoi_gian_dat,
                       so_nguoi, ghi_chu, trang_thai
                FROM dat_ban
                WHERE ban_id = ?
                ORDER BY thoi_gian_dat DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, banId);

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

    /** Đặt bàn đang chờ (DangCho) của một bàn cụ thể - dùng để hiển thị trên sơ đồ bàn/kiểm tra trùng. */
    public DatBan getDatBanDangChoByBanId(int banId) {
        String sql = """
                SELECT dat_ban_id, ban_id, ten_khach, so_dien_thoai, thoi_gian_dat,
                       so_nguoi, ghi_chu, trang_thai
                FROM dat_ban
                WHERE ban_id = ? AND trang_thai = N'DangCho'
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, banId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    /** Toàn bộ đặt bàn đang chờ (mọi bàn) - dùng để dựng sơ đồ bàn mà không truy vấn từng bàn một. */
    public List<DatBan> getAllDangCho() {
        List<DatBan> list = new ArrayList<>();

        String sql = """
                SELECT dat_ban_id, ban_id, ten_khach, so_dien_thoai, thoi_gian_dat,
                       so_nguoi, ghi_chu, trang_thai
                FROM dat_ban
                WHERE trang_thai = N'DangCho'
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

    /** Đặt bàn còn "DangCho" nhưng đã trễ giờ hẹn so với thời điểm truyền vào (kèm tên bàn để báo cảnh báo). */
    public List<DatBan> getDatBanQuaGio(LocalDateTime now) {
        List<DatBan> list = new ArrayList<>();

        String sql = """
                SELECT db.dat_ban_id, db.ban_id, db.ten_khach, db.so_dien_thoai, db.thoi_gian_dat,
                       db.so_nguoi, db.ghi_chu, db.trang_thai, bc.ten_ban
                FROM dat_ban db
                JOIN ban_cafe bc ON db.ban_id = bc.ban_id
                WHERE db.trang_thai = N'DangCho' AND db.thoi_gian_dat < ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(now));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DatBan datBan = mapResultSet(rs);
                    datBan.setTenBan(rs.getString("ten_ban"));
                    list.add(datBan);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(DatBan datBan) {
        String sql = """
                INSERT INTO dat_ban
                (ban_id, ten_khach, so_dien_thoai, thoi_gian_dat, so_nguoi, ghi_chu, trang_thai)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, datBan.getBanId());
            ps.setString(2, datBan.getTenKhach());
            ps.setString(3, datBan.getSoDienThoai());
            ps.setTimestamp(4, Timestamp.valueOf(datBan.getThoiGianDat()));

            if (datBan.getSoNguoi() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, datBan.getSoNguoi());
            }

            ps.setString(6, datBan.getGhiChu());
            ps.setString(7, datBan.getTrangThai() != null ? datBan.getTrangThai() : "DangCho");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(DatBan datBan) {
        String sql = """
                UPDATE dat_ban
                SET ban_id = ?,
                    ten_khach = ?,
                    so_dien_thoai = ?,
                    thoi_gian_dat = ?,
                    so_nguoi = ?,
                    ghi_chu = ?,
                    trang_thai = ?
                WHERE dat_ban_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, datBan.getBanId());
            ps.setString(2, datBan.getTenKhach());
            ps.setString(3, datBan.getSoDienThoai());
            ps.setTimestamp(4, Timestamp.valueOf(datBan.getThoiGianDat()));

            if (datBan.getSoNguoi() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, datBan.getSoNguoi());
            }

            ps.setString(6, datBan.getGhiChu());
            ps.setString(7, datBan.getTrangThai());
            ps.setInt(8, datBan.getDatBanId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateTrangThai(int datBanId, String trangThai) {
        String sql = "UPDATE dat_ban SET trang_thai = ? WHERE dat_ban_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trangThai);
            ps.setInt(2, datBanId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(int datBanId) {
        String sql = "DELETE FROM dat_ban WHERE dat_ban_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, datBanId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean huyDatBan(int datBanId) {
        return updateTrangThai(datBanId, "DaHuy");
    }

    public boolean nhanBan(int datBanId) {
        return updateTrangThai(datBanId, "DaNhanBan");
    }

    private DatBan mapResultSet(ResultSet rs) throws SQLException {
        DatBan datBan = new DatBan();

        datBan.setDatBanId(rs.getInt("dat_ban_id"));
        datBan.setBanId(rs.getInt("ban_id"));
        datBan.setTenKhach(rs.getString("ten_khach"));
        datBan.setSoDienThoai(rs.getString("so_dien_thoai"));

        Timestamp thoiGianDat = rs.getTimestamp("thoi_gian_dat");
        if (thoiGianDat != null) {
            datBan.setThoiGianDat(thoiGianDat.toLocalDateTime());
        }

        int soNguoi = rs.getInt("so_nguoi");
        datBan.setSoNguoi(rs.wasNull() ? null : soNguoi);

        datBan.setGhiChu(rs.getString("ghi_chu"));
        datBan.setTrangThai(rs.getString("trang_thai"));

        return datBan;
    }
}
