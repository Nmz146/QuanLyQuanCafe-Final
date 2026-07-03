package com.qlcafe.controller;

import com.qlcafe.dao.DoanhThuDAO;
import com.qlcafe.model.DoanhThu;
import com.qlcafe.view.revenue.DoanhThuPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class DoanhThuController {

    private final DoanhThuPanel view;
    private final DoanhThuDAO dao;

    public DoanhThuController(DoanhThuPanel view) {
        this.view = view;
        this.dao = new DoanhThuDAO();

        initEvents();
    }

    private void initEvents() {
        view.getBtnThongKe().addActionListener(e -> thongKe());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());
    }

    private void thongKe() {
        String tuNgayText = view.getTxtTuNgay().getText().trim();
        String denNgayText = view.getTxtDenNgay().getText().trim();

        if (tuNgayText.isEmpty() || denNgayText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "Vui lòng nhập đầy đủ từ ngày và đến ngày!\nĐịnh dạng: yyyy-MM-dd"
            );
            return;
        }

        LocalDate tuNgay;
        LocalDate denNgay;

        try {
            tuNgay = LocalDate.parse(tuNgayText);
            denNgay = LocalDate.parse(denNgayText);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(
                    view,
                    "Ngày không hợp lệ!\nVui lòng nhập theo định dạng: yyyy-MM-dd"
            );
            return;
        }

        if (tuNgay.isAfter(denNgay)) {
            JOptionPane.showMessageDialog(
                    view,
                    "Từ ngày không được lớn hơn đến ngày!"
            );
            return;
        }

        List<DoanhThu> danhSach = dao.thongKeTheoNgay(tuNgay, denNgay);

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        int tongSoHoaDon = 0;
        double tongDoanhThu = 0;

        for (DoanhThu dt : danhSach) {
            model.addRow(new Object[]{
                    dt.getNgay(),
                    dt.getSoHoaDon(),
                    dt.getTongDoanhThu()
            });

            tongSoHoaDon += dt.getSoHoaDon();
            tongDoanhThu += dt.getTongDoanhThu();
        }

        view.getLblSoHoaDon().setText("Số hóa đơn: " + tongSoHoaDon);
        view.getLblTongDoanhThu().setText("Tổng doanh thu: " + tongDoanhThu + " VNĐ");

        if (danhSach.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "Không có dữ liệu doanh thu trong khoảng thời gian đã chọn!"
            );
        }
    }

    private void lamMoi() {
        view.getTxtTuNgay().setText("");
        view.getTxtDenNgay().setText("");

        view.getTableModel().setRowCount(0);

        view.getLblSoHoaDon().setText("Số hóa đơn: 0");
        view.getLblTongDoanhThu().setText("Tổng doanh thu: 0 VNĐ");
    }
}