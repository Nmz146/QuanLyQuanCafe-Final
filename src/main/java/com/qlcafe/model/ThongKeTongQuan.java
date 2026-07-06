package com.qlcafe.model;

/** Số liệu tổng quan hiển thị ở card đầu màn Thống kê doanh thu, chỉ tính hóa đơn DaThanhToan. */
public class ThongKeTongQuan {
    private double tongDoanhThu;
    private int tongSoHoaDon;
    private int tongSoMonBan;

    public ThongKeTongQuan() {
    }

    public double getTongDoanhThu() {
        return tongDoanhThu;
    }

    public void setTongDoanhThu(double tongDoanhThu) {
        this.tongDoanhThu = tongDoanhThu;
    }

    public int getTongSoHoaDon() {
        return tongSoHoaDon;
    }

    public void setTongSoHoaDon(int tongSoHoaDon) {
        this.tongSoHoaDon = tongSoHoaDon;
    }

    public int getTongSoMonBan() {
        return tongSoMonBan;
    }

    public void setTongSoMonBan(int tongSoMonBan) {
        this.tongSoMonBan = tongSoMonBan;
    }

    /** Doanh thu trung bình mỗi hóa đơn - tính từ tongDoanhThu/tongSoHoaDon, tránh chia 0. */
    public double getDoanhThuTrungBinh() {
        return tongSoHoaDon == 0 ? 0 : tongDoanhThu / tongSoHoaDon;
    }
}
