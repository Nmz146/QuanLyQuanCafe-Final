package com.qlcafe.dao;

import com.qlcafe.model.HoaDon;
import com.qlcafe.model.NhanVienDangPhucVu;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HoaDonDAO {

    // Dùng để sơ đồ bàn tự sửa DangSuDung là trạng thái ưu tiên cao nhất
    public Set<Integer> getBanIdDangPhucVu() {
        Set<Integer> set = new HashSet<>();

        String sql = "SELECT ban_id FROM hoa_don WHERE trang_thai = N'DangPhucVu' AND ban_id IS NOT NULL";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                set.add(rs.getInt("ban_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return set;
    }

    // Dùng cho khu vực "Nhân viên đang phục vụ" trên Sơ đồ bàn
    public List<NhanVienDangPhucVu> getDangPhucVuKemNhanVien() {
        List<NhanVienDangPhucVu> list = new ArrayList<>();

        String sql = """
                SELECT nv.ho_ten AS ten_nhan_vien, bc.ten_ban AS ten_ban, hd.thoi_gian_mo
                FROM hoa_don hd
                JOIN tai_khoan tk ON hd.tai_khoan_id = tk.tai_khoan_id
                JOIN nhan_vien nv ON tk.nhan_vien_id = nv.nhan_vien_id
                LEFT JOIN ban_cafe bc ON hd.ban_id = bc.ban_id
                WHERE hd.trang_thai = N'DangPhucVu'
                ORDER BY hd.thoi_gian_mo ASC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhanVienDangPhucVu item = new NhanVienDangPhucVu();
                item.setTenNhanVien(rs.getString("ten_nhan_vien"));
                item.setTenBan(rs.getString("ten_ban"));

                Timestamp tgm = rs.getTimestamp("thoi_gian_mo");
                if (tgm != null) {
                    item.setThoiGianMo(tgm.toLocalDateTime());
                }

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<HoaDon> getAll() {
        List<HoaDon> list = new ArrayList<>();

        String sql = """
                SELECT hoa_don_id, ma_hoa_don, ban_id, tai_khoan_id,
                       loai_hoa_don, thoi_gian_mo, thoi_gian_thanh_toan,
                       trang_thai, tong_tien
                FROM hoa_don
                ORDER BY hoa_don_id DESC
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

    public HoaDon getHoaDonDangPhucVuTheoBan(int banId) {
        String sql = """
                SELECT hoa_don_id, ma_hoa_don, ban_id, tai_khoan_id,
                       loai_hoa_don, thoi_gian_mo, thoi_gian_thanh_toan,
                       trang_thai, tong_tien
                FROM hoa_don
                WHERE ban_id = ? AND trang_thai = N'DangPhucVu'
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

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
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

    public boolean huyHoaDon(int hoaDonId) {
        String sql = """
                UPDATE hoa_don
                SET trang_thai = N'DaHuy',
                    thoi_gian_thanh_toan = GETDATE()
                WHERE hoa_don_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hoaDonId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Truyền null để bỏ qua tiêu chí đó. Dùng chung cho cả màn "Hóa đơn" (chiLichSu=false,
    // lọc theo thời gian mở) và "Lịch sử hóa đơn" (chiLichSu=true, lọc theo thời gian thanh toán)
    public List<HoaDon> locHoaDon(boolean chiLichSu, LocalDate tuNgay, LocalDate denNgay,
                                   Integer nhanVienId, Integer banId) {
        return locHoaDon(chiLichSu, tuNgay, denNgay, nhanVienId, banId, null);
    }

    public List<HoaDon> locHoaDon(boolean chiLichSu, LocalDate tuNgay, LocalDate denNgay,
                                   Integer nhanVienId, Integer banId, String maHoaDonKeyword) {
        List<HoaDon> list = new ArrayList<>();

        String cotThoiGian = chiLichSu ? "hd.thoi_gian_thanh_toan" : "hd.thoi_gian_mo";

        StringBuilder sql = new StringBuilder("""
                SELECT hd.hoa_don_id, hd.ma_hoa_don, hd.ban_id, hd.tai_khoan_id,
                       hd.loai_hoa_don, hd.thoi_gian_mo, hd.thoi_gian_thanh_toan,
                       hd.trang_thai, hd.tong_tien,
                       nv.nhan_vien_id, nv.ho_ten AS ten_nhan_vien
                FROM hoa_don hd
                JOIN tai_khoan tk ON hd.tai_khoan_id = tk.tai_khoan_id
                JOIN nhan_vien nv ON tk.nhan_vien_id = nv.nhan_vien_id
                WHERE 1 = 1
                """);

        if (chiLichSu) {
            sql.append(" AND hd.trang_thai IN (N'DaThanhToan', N'DaHuy')");
        }
        if (tuNgay != null) {
            sql.append(" AND CAST(").append(cotThoiGian).append(" AS DATE) >= ?");
        }
        if (denNgay != null) {
            sql.append(" AND CAST(").append(cotThoiGian).append(" AS DATE) <= ?");
        }
        if (nhanVienId != null) {
            sql.append(" AND nv.nhan_vien_id = ?");
        }
        if (banId != null) {
            sql.append(" AND hd.ban_id = ?");
        }
        if (maHoaDonKeyword != null && !maHoaDonKeyword.isEmpty()) {
            sql.append(" AND hd.ma_hoa_don LIKE ?");
        }

        sql.append(" ORDER BY hd.hoa_don_id DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int i = 1;
            if (tuNgay != null) ps.setDate(i++, Date.valueOf(tuNgay));
            if (denNgay != null) ps.setDate(i++, Date.valueOf(denNgay));
            if (nhanVienId != null) ps.setInt(i++, nhanVienId);
            if (banId != null) ps.setInt(i++, banId);
            if (maHoaDonKeyword != null && !maHoaDonKeyword.isEmpty()) ps.setString(i++, "%" + maHoaDonKeyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = mapResultSet(rs);
                    hd.setNhanVienId(rs.getInt("nhan_vien_id"));
                    hd.setTenNhanVien(rs.getString("ten_nhan_vien"));
                    list.add(hd);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private HoaDon mapResultSet(ResultSet rs) throws SQLException {
        HoaDon hd = new HoaDon();

        hd.setHoaDonId(rs.getInt("hoa_don_id"));
        hd.setMaHoaDon(rs.getString("ma_hoa_don"));

        int banId = rs.getInt("ban_id");
        hd.setBanId(rs.wasNull() ? null : banId);

        hd.setTaiKhoanId(rs.getInt("tai_khoan_id"));
        hd.setLoaiHoaDon(rs.getString("loai_hoa_don"));

        Timestamp thoiGianMo = rs.getTimestamp("thoi_gian_mo");
        if (thoiGianMo != null) {
            hd.setThoiGianMo(thoiGianMo.toLocalDateTime());
        }

        Timestamp thoiGianThanhToan = rs.getTimestamp("thoi_gian_thanh_toan");
        if (thoiGianThanhToan != null) {
            hd.setThoiGianThanhToan(thoiGianThanhToan.toLocalDateTime());
        }

        hd.setTrangThai(rs.getString("trang_thai"));
        hd.setTongTien(rs.getDouble("tong_tien"));

        return hd;
    }
}