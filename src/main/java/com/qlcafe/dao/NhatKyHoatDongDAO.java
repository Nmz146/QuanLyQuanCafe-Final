package com.qlcafe.dao;

import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class NhatKyHoatDongDAO {

    public boolean insert(NhatKyHoatDong log) {
        String sql = """
                INSERT INTO nhat_ky_hoat_dong
                (tai_khoan_id, hanh_dong, doi_tuong, doi_tuong_id, noi_dung, thoi_gian)
                VALUES (?, ?, ?, ?, ?, GETDATE())
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (log.getTaiKhoanId() == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, log.getTaiKhoanId());
            }

            ps.setString(2, log.getHanhDong());
            ps.setString(3, log.getDoiTuong());

            if (log.getDoiTuongId() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, log.getDoiTuongId());
            }

            ps.setString(5, log.getNoiDung());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<NhatKyHoatDong> getAll() {
        List<NhatKyHoatDong> list = new ArrayList<>();

        String sql = """
                SELECT nhat_ky_id, tai_khoan_id, hanh_dong,
                       doi_tuong, doi_tuong_id, noi_dung, thoi_gian
                FROM nhat_ky_hoat_dong
                ORDER BY thoi_gian DESC
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhatKyHoatDong log = new NhatKyHoatDong();

                log.setNhatKyId(rs.getInt("nhat_ky_id"));

                int taiKhoanId = rs.getInt("tai_khoan_id");
                if (rs.wasNull()) {
                    log.setTaiKhoanId(null);
                } else {
                    log.setTaiKhoanId(taiKhoanId);
                }

                log.setHanhDong(rs.getString("hanh_dong"));
                log.setDoiTuong(rs.getString("doi_tuong"));

                int doiTuongId = rs.getInt("doi_tuong_id");
                if (rs.wasNull()) {
                    log.setDoiTuongId(null);
                } else {
                    log.setDoiTuongId(doiTuongId);
                }

                log.setNoiDung(rs.getString("noi_dung"));

                Timestamp thoiGian = rs.getTimestamp("thoi_gian");
                if (thoiGian != null) {
                    log.setThoiGian(thoiGian.toLocalDateTime());
                }

                list.add(log);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}