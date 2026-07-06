package com.qlcafe.dao;

import com.qlcafe.model.DoanhThu;
import com.qlcafe.model.DoanhThuTheoLoai;
import com.qlcafe.model.ThongKeTongQuan;
import com.qlcafe.model.TopDoUong;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DoanhThuDAO {

    /** Số liệu tổng quan cho card đầu màn: tổng doanh thu, tổng hóa đơn, tổng số món bán. */
    public ThongKeTongQuan layTongQuan(LocalDate tuNgay, LocalDate denNgay) {
        ThongKeTongQuan tk = new ThongKeTongQuan();

        String sql = """
                SELECT COUNT(*) AS so_hoa_don, ISNULL(SUM(tong_tien), 0) AS tong_doanh_thu
                FROM hoa_don
                WHERE trang_thai = N'DaThanhToan'
                  AND CAST(thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    tk.setTongSoHoaDon(rs.getInt("so_hoa_don"));
                    tk.setTongDoanhThu(rs.getDouble("tong_doanh_thu"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        tk.setTongSoMonBan(tongSoMonBan(tuNgay, denNgay));

        return tk;
    }

    /**
     * Toàn bộ đồ uống có phát sinh doanh thu trong khoảng thời gian (không giới hạn top N),
     * kèm mã món/loại, sắp xếp giảm dần theo doanh thu - dùng cho tab "Theo đồ uống".
     * Tỷ trọng % được tính ở tầng controller (cần biết tổng doanh thu toàn bộ trước).
     */
    public List<TopDoUong> doanhThuTatCaDoUong(LocalDate tuNgay, LocalDate denNgay) {
        List<TopDoUong> list = new ArrayList<>();

        String sql = """
                SELECT d.ma_mon, d.ten_mon, l.ten_loai,
                       SUM(ct.so_luong) AS so_luong_ban,
                       SUM(ct.thanh_tien) AS tong_tien
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.hoa_don_id = hd.hoa_don_id
                JOIN do_uong d ON ct.do_uong_id = d.do_uong_id
                JOIN loai_do_uong l ON d.loai_id = l.loai_id
                WHERE hd.trang_thai = N'DaThanhToan'
                  AND CAST(hd.thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                GROUP BY d.ma_mon, d.ten_mon, l.ten_loai
                ORDER BY tong_tien DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TopDoUong td = new TopDoUong();
                    td.setMaMon(rs.getString("ma_mon"));
                    td.setTenMon(rs.getString("ten_mon"));
                    td.setTenLoai(rs.getString("ten_loai"));
                    td.setSoLuongBan(rs.getInt("so_luong_ban"));
                    td.setTongTien(rs.getDouble("tong_tien"));
                    list.add(td);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DoanhThu> thongKeTheoThang(LocalDate tuNgay, LocalDate denNgay) {
        List<DoanhThu> list = new ArrayList<>();

        String sql = """
                SELECT FORMAT(thoi_gian_thanh_toan, 'yyyy-MM') AS nhan,
                       COUNT(*) AS so_hoa_don,
                       SUM(tong_tien) AS tong_doanh_thu
                FROM hoa_don
                WHERE trang_thai = N'DaThanhToan'
                  AND CAST(thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                GROUP BY FORMAT(thoi_gian_thanh_toan, 'yyyy-MM')
                ORDER BY nhan
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DoanhThu dt = new DoanhThu();
                    dt.setNhan(rs.getString("nhan"));
                    dt.setSoHoaDon(rs.getInt("so_hoa_don"));
                    dt.setTongDoanhThu(rs.getDouble("tong_doanh_thu"));
                    list.add(dt);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DoanhThu> thongKeTheoNam(LocalDate tuNgay, LocalDate denNgay) {
        List<DoanhThu> list = new ArrayList<>();

        String sql = """
                SELECT FORMAT(thoi_gian_thanh_toan, 'yyyy') AS nhan,
                       COUNT(*) AS so_hoa_don,
                       SUM(tong_tien) AS tong_doanh_thu
                FROM hoa_don
                WHERE trang_thai = N'DaThanhToan'
                  AND CAST(thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                GROUP BY FORMAT(thoi_gian_thanh_toan, 'yyyy')
                ORDER BY nhan
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DoanhThu dt = new DoanhThu();
                    dt.setNhan(rs.getString("nhan"));
                    dt.setSoHoaDon(rs.getInt("so_hoa_don"));
                    dt.setTongDoanhThu(rs.getDouble("tong_doanh_thu"));
                    list.add(dt);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /** Doanh thu và số lượng bán gộp theo loại đồ uống, sắp xếp giảm dần theo doanh thu. */
    public List<DoanhThuTheoLoai> doanhThuTheoLoaiDoUong(LocalDate tuNgay, LocalDate denNgay) {
        List<DoanhThuTheoLoai> list = new ArrayList<>();

        String sql = """
                SELECT l.ten_loai,
                       SUM(ct.so_luong) AS so_luong_ban,
                       SUM(ct.thanh_tien) AS tong_tien
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.hoa_don_id = hd.hoa_don_id
                JOIN do_uong d ON ct.do_uong_id = d.do_uong_id
                JOIN loai_do_uong l ON d.loai_id = l.loai_id
                WHERE hd.trang_thai = N'DaThanhToan'
                  AND CAST(hd.thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                GROUP BY l.ten_loai
                ORDER BY tong_tien DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DoanhThuTheoLoai dt = new DoanhThuTheoLoai();
                    dt.setTenLoai(rs.getString("ten_loai"));
                    dt.setSoLuongBan(rs.getInt("so_luong_ban"));
                    dt.setTongTien(rs.getDouble("tong_tien"));
                    list.add(dt);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    /** Tổng số món (số lượng) đã bán trong khoảng thời gian, dùng cho thẻ số liệu tổng quan. */
    public int tongSoMonBan(LocalDate tuNgay, LocalDate denNgay) {
        String sql = """
                SELECT SUM(ct.so_luong) AS tong_so_mon
                FROM chi_tiet_hoa_don ct
                JOIN hoa_don hd ON ct.hoa_don_id = hd.hoa_don_id
                WHERE hd.trang_thai = N'DaThanhToan'
                  AND CAST(hd.thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("tong_so_mon");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public List<DoanhThu> thongKeTheoNgay(LocalDate tuNgay, LocalDate denNgay) {
        List<DoanhThu> list = new ArrayList<>();

        String sql = """
                SELECT CAST(thoi_gian_thanh_toan AS DATE) AS ngay,
                       COUNT(*) AS so_hoa_don,
                       SUM(tong_tien) AS tong_doanh_thu
                FROM hoa_don
                WHERE trang_thai = N'DaThanhToan'
                  AND CAST(thoi_gian_thanh_toan AS DATE) BETWEEN ? AND ?
                GROUP BY CAST(thoi_gian_thanh_toan AS DATE)
                ORDER BY ngay
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tuNgay));
            ps.setDate(2, Date.valueOf(denNgay));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DoanhThu dt = new DoanhThu();
                    dt.setNgay(rs.getDate("ngay").toLocalDate());
                    dt.setNhan(dt.getNgay().toString());
                    dt.setSoHoaDon(rs.getInt("so_hoa_don"));
                    dt.setTongDoanhThu(rs.getDouble("tong_doanh_thu"));
                    list.add(dt);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}