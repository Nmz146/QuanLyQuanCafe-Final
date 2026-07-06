package com.qlcafe.controller;

import com.qlcafe.dao.DoanhThuDAO;
import com.qlcafe.model.DoanhThu;
import com.qlcafe.model.DoanhThuTheoLoai;
import com.qlcafe.model.ThongKeTongQuan;
import com.qlcafe.model.TopDoUong;
import com.qlcafe.view.revenue.DoanhThuPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Chỉ tính hóa đơn trạng thái DaThanhToan (xem các câu SQL trong DoanhThuDAO). */
public class DoanhThuController {

    private final DoanhThuPanel view;
    private final DoanhThuDAO dao;
    private final NumberFormat dinhDangTien = NumberFormat.getInstance(Locale.US);

    public DoanhThuController(DoanhThuPanel view) {
        this.view = view;
        this.dao = new DoanhThuDAO();

        initEvents();
        datKhoangNgay(LocalDate.now(), LocalDate.now());
        thongKe();
    }

    private void initEvents() {
        view.getBtnHomNay().addActionListener(e -> {
            LocalDate homNay = LocalDate.now();
            datKhoangNgay(homNay, homNay);
            thongKe();
        });
        view.getBtnBay7Ngay().addActionListener(e -> {
            LocalDate homNay = LocalDate.now();
            datKhoangNgay(homNay.minusDays(6), homNay);
            thongKe();
        });
        view.getBtnThangNay().addActionListener(e -> {
            LocalDate homNay = LocalDate.now();
            datKhoangNgay(homNay.withDayOfMonth(1), homNay);
            thongKe();
        });
        view.getBtnNamNay().addActionListener(e -> {
            LocalDate homNay = LocalDate.now();
            datKhoangNgay(homNay.withDayOfYear(1), homNay);
            thongKe();
        });
        view.getBtnThongKe().addActionListener(e -> thongKe());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());
    }

    private void datKhoangNgay(LocalDate tuNgay, LocalDate denNgay) {
        view.getSpnTuNgay().setValue(Date.from(tuNgay.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        view.getSpnDenNgay().setValue(Date.from(denNgay.atStartOfDay(ZoneId.systemDefault()).toInstant()));
    }

    private void thongKe() {
        LocalDate tuNgay = layNgayTuSpinner(view.getSpnTuNgay());
        LocalDate denNgay = layNgayTuSpinner(view.getSpnDenNgay());

        if (tuNgay.isAfter(denNgay)) {
            JOptionPane.showMessageDialog(view, "Từ ngày không được lớn hơn đến ngày!");
            return;
        }

        ThongKeTongQuan tongQuan = dao.layTongQuan(tuNgay, denNgay);
        hienThiTongQuan(tongQuan);

        capNhatTabDoUong(tuNgay, denNgay, tongQuan.getTongDoanhThu());
        capNhatTabLoai(tuNgay, denNgay, tongQuan.getTongDoanhThu());
        capNhatTabTheoNgay(tuNgay, denNgay);
    }

    private void hienThiTongQuan(ThongKeTongQuan tk) {
        view.getLblTongDoanhThu().setText("Tổng doanh thu: " + dinhDangTien.format(tk.getTongDoanhThu()) + " VNĐ");
        view.getLblTongSoHoaDon().setText("Tổng hóa đơn: " + tk.getTongSoHoaDon());
        view.getLblTongSoMonBan().setText("Tổng số món bán: " + tk.getTongSoMonBan());
        view.getLblDoanhThuTrungBinh().setText("TB / hóa đơn: " + dinhDangTien.format(tk.getDoanhThuTrungBinh()) + " VNĐ");
    }

    private void capNhatTabDoUong(LocalDate tuNgay, LocalDate denNgay, double tongDoanhThu) {
        List<TopDoUong> danhSach = dao.doanhThuTatCaDoUong(tuNgay, denNgay);

        DefaultTableModel model = view.getTableDoUongModel();
        model.setRowCount(0);

        for (TopDoUong td : danhSach) {
            double tyTrong = tongDoanhThu <= 0 ? 0 : (td.getTongTien() / tongDoanhThu) * 100;

            model.addRow(new Object[]{
                    td.getMaMon(),
                    td.getTenMon(),
                    td.getTenLoai(),
                    td.getSoLuongBan(),
                    dinhDangTien.format(td.getTongTien()) + " VNĐ",
                    tyTrong
            });
        }
    }

    private void capNhatTabLoai(LocalDate tuNgay, LocalDate denNgay, double tongDoanhThu) {
        List<DoanhThuTheoLoai> danhSach = dao.doanhThuTheoLoaiDoUong(tuNgay, denNgay);

        DefaultTableModel model = view.getTableLoaiModel();
        model.setRowCount(0);

        List<String> nhanBieuDo = new ArrayList<>();
        List<Double> giaTriBieuDo = new ArrayList<>();

        for (DoanhThuTheoLoai dt : danhSach) {
            double tyTrong = tongDoanhThu <= 0 ? 0 : (dt.getTongTien() / tongDoanhThu) * 100;

            model.addRow(new Object[]{
                    dt.getTenLoai(),
                    dt.getSoLuongBan(),
                    dinhDangTien.format(dt.getTongTien()) + " VNĐ",
                    tyTrong
            });

            nhanBieuDo.add(dt.getTenLoai());
            giaTriBieuDo.add(dt.getTongTien());
        }

        view.getBieuDoTronTongQuan().setDuLieu(nhanBieuDo, giaTriBieuDo);
    }

    private void capNhatTabTheoNgay(LocalDate tuNgay, LocalDate denNgay) {
        List<DoanhThu> danhSach = dao.thongKeTheoNgay(tuNgay, denNgay);

        DefaultTableModel model = view.getTableNgayModel();
        model.setRowCount(0);

        List<String> nhanBieuDo = new ArrayList<>();
        List<Double> giaTriBieuDo = new ArrayList<>();

        for (DoanhThu dt : danhSach) {
            model.addRow(new Object[]{
                    dt.getNhan(),
                    dt.getSoHoaDon(),
                    dinhDangTien.format(dt.getTongDoanhThu()) + " VNĐ"
            });

            nhanBieuDo.add(dt.getNhan());
            giaTriBieuDo.add(dt.getTongDoanhThu());
        }

        view.getBieuDoCotTongQuan().setDuLieu(nhanBieuDo, giaTriBieuDo);
    }

    private void lamMoi() {
        LocalDate homNay = LocalDate.now();
        datKhoangNgay(homNay, homNay);

        view.getTableDoUongModel().setRowCount(0);
        view.getTableLoaiModel().setRowCount(0);
        view.getTableNgayModel().setRowCount(0);
        view.getBieuDoCotTongQuan().setDuLieu(List.of(), List.of());
        view.getBieuDoTronTongQuan().setDuLieu(List.of(), List.of());

        view.getLblTongDoanhThu().setText("Tổng doanh thu: 0 VNĐ");
        view.getLblTongSoHoaDon().setText("Tổng hóa đơn: 0");
        view.getLblTongSoMonBan().setText("Tổng số món bán: 0");
        view.getLblDoanhThuTrungBinh().setText("TB / hóa đơn: 0 VNĐ");
    }

    private LocalDate layNgayTuSpinner(JSpinner spinner) {
        Date d = (Date) spinner.getValue();
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
