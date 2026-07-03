package com.qlcafe.controller;

import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.view.log.NhatKyHoatDongPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class NhatKyHoatDongController {

    private final NhatKyHoatDongPanel view;
    private final NhatKyHoatDongDAO dao;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public NhatKyHoatDongController(NhatKyHoatDongPanel view) {
        this.view = view;
        this.dao = new NhatKyHoatDongDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnLamMoi().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
            loadData();
        });

        view.getBtnTim().addActionListener(e -> timKiem());
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<NhatKyHoatDong> danhSach = dao.getAll();

        for (NhatKyHoatDong log : danhSach) {
            String thoiGian = "";

            if (log.getThoiGian() != null) {
                thoiGian = log.getThoiGian().format(formatter);
            }

            model.addRow(new Object[]{
                    log.getNhatKyId(),
                    log.getTaiKhoanId(),
                    log.getHanhDong(),
                    log.getDoiTuong(),
                    log.getDoiTuongId(),
                    log.getNoiDung(),
                    thoiGian
            });
        }
    }

    private void timKiem() {
        String keyword = view.getTxtTimKiem().getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập từ khóa cần tìm!");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        for (int i = 0; i < model.getRowCount(); i++) {
            String hanhDong = model.getValueAt(i, 2).toString().toLowerCase();
            String noiDung = model.getValueAt(i, 5).toString().toLowerCase();

            if (hanhDong.contains(keyword) || noiDung.contains(keyword)) {
                view.getTable().setRowSelectionInterval(i, i);
                view.getTable().scrollRectToVisible(
                        view.getTable().getCellRect(i, 0, true)
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(view, "Không tìm thấy nhật ký phù hợp!");
    }
}