package com.qlcafe.dao;

import com.qlcafe.model.DoanhThu;
import com.qlcafe.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DoanhThuDAO {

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