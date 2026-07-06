package com.qlcafe.controller;

import com.qlcafe.dao.DoanhThuDAO;
import com.qlcafe.model.DoanhThu;
import com.qlcafe.model.DoanhThuTheoLoai;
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

public class DoanhThuController {

    private final DoanhThuPanel view;
    private final DoanhThuDAO dao;
    private final NumberFormat dinhDangTien = NumberFormat.getInstance(new Locale("vi", "VN"));

    public DoanhThuController(DoanhThuPanel view) {
        this.view = view;
        this.dao = new DoanhThuDAO();

        initEvents();
        thongKe();
    }

    private void initEvents() {
        view.getBtnThongKe().addActionListener(e -> thongKe());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());
    }

    private void thongKe() {
        LocalDate tuNgay = layNgayTuSpinner(view.getSpnTuNgay());
        LocalDate denNgay = layNgayTuSpinner(view.getSpnDenNgay());

        if (tuNgay.isAfter(denNgay)) {
            JOptionPane.showMessageDialog(view, "Từ ngày không được lớn hơn đến ngày!");
            return;
        }

        String kieu = view.getCboKieuThongKe().getSelectedItem().toString();

        List<DoanhThu> danhSach;
        switch (kieu) {
            case "Theo tháng":
                danhSach = dao.thongKeTheoThang(tuNgay, denNgay);
                break;
            case "Theo năm":
                danhSach = dao.thongKeTheoNam(tuNgay, denNgay);
                break;
            default:
                danhSach = dao.thongKeTheoNgay(tuNgay, denNgay);
                break;
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        int tongSoHoaDon = 0;
        double tongDoanhThu = 0;

        List<String> nhanBieuDo = new ArrayList<>();
        List<Double> giaTriBieuDo = new ArrayList<>();

        for (DoanhThu dt : danhSach) {
            model.addRow(new Object[]{
                    dt.getNhan(),
                    dt.getSoHoaDon(),
                    dinhDangTien.format(dt.getTongDoanhThu())
            });

            tongSoHoaDon += dt.getSoHoaDon();
            tongDoanhThu += dt.getTongDoanhThu();

            nhanBieuDo.add(dt.getNhan());
            giaTriBieuDo.add(dt.getTongDoanhThu());
        }

        view.getBieuDoCot().setDuLieu(nhanBieuDo, giaTriBieuDo);

        int tongSoMonBan = dao.tongSoMonBan(tuNgay, denNgay);

        view.getLblSoHoaDon().setText("Tổng số hóa đơn: " + tongSoHoaDon);
        view.getLblSoMonBan().setText("Tổng số món bán: " + tongSoMonBan);
        view.getLblTongDoanhThu().setText("Tổng doanh thu: " + dinhDangTien.format(tongDoanhThu) + " VNĐ");

        thongKeTopSanPham(tuNgay, denNgay);
    }

    private void thongKeTopSanPham(LocalDate tuNgay, LocalDate denNgay) {
        List<TopDoUong> topDoUong = dao.topDoUongBanChay(tuNgay, denNgay, 10);

        DefaultTableModel modelTop = view.getTableTopDoUongModel();
        modelTop.setRowCount(0);

        for (TopDoUong td : topDoUong) {
            modelTop.addRow(new Object[]{
                    td.getTenMon(),
                    td.getSoLuongBan(),
                    dinhDangTien.format(td.getTongTien())
            });
        }

        List<DoanhThuTheoLoai> theoLoai = dao.doanhThuTheoLoaiDoUong(tuNgay, denNgay);

        DefaultTableModel modelLoai = view.getTableTheoLoaiModel();
        modelLoai.setRowCount(0);

        List<String> nhanBieuDo = new ArrayList<>();
        List<Double> giaTriBieuDo = new ArrayList<>();

        for (DoanhThuTheoLoai dt : theoLoai) {
            modelLoai.addRow(new Object[]{
                    dt.getTenLoai(),
                    dt.getSoLuongBan(),
                    dinhDangTien.format(dt.getTongTien())
            });

            nhanBieuDo.add(dt.getTenLoai());
            giaTriBieuDo.add(dt.getTongTien());
        }

        view.getBieuDoTron().setDuLieu(nhanBieuDo, giaTriBieuDo);
    }

    private void lamMoi() {
        view.getTableModel().setRowCount(0);
        view.getTableTopDoUongModel().setRowCount(0);
        view.getTableTheoLoaiModel().setRowCount(0);
        view.getBieuDoCot().setDuLieu(List.of(), List.of());
        view.getBieuDoTron().setDuLieu(List.of(), List.of());

        view.getLblSoHoaDon().setText("Tổng số hóa đơn: 0");
        view.getLblSoMonBan().setText("Tổng số món bán: 0");
        view.getLblTongDoanhThu().setText("Tổng doanh thu: 0 VNĐ");
    }

    private LocalDate layNgayTuSpinner(JSpinner spinner) {
        Date d = (Date) spinner.getValue();
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
