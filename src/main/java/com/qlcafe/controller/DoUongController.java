package com.qlcafe.controller;

import com.qlcafe.view.menu.DoUongPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DoUongController {

    private final DoUongPanel view;

    public DoUongController(DoUongPanel view) {
        this.view = view;
        initEvents();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themDoUong());
        view.getBtnSua().addActionListener(e -> suaDoUong());
        view.getBtnXoa().addActionListener(e -> xoaDoUong());
        view.getBtnLamMoi().addActionListener(e -> lamMoiForm());
        view.getBtnTim().addActionListener(e -> timKiem());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void themDoUong() {
        DefaultTableModel model = view.getTableModel();

        String maMon = view.getTxtMaMon().getText().trim();
        String tenMon = view.getTxtTenMon().getText().trim();
        String donGia = view.getTxtDonGia().getText().trim();
        String donVi = view.getTxtDonViTinh().getText().trim();

        if (maMon.isEmpty() || tenMon.isEmpty() || donGia.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã món, tên món và đơn giá!");
            return;
        }

        int id = model.getRowCount() + 1;

        model.addRow(new Object[]{
                id,
                maMon,
                tenMon,
                view.getCboLoaiDoUong().getSelectedItem(),
                donGia,
                donVi,
                view.getCboTrangThai().getSelectedItem()
        });

        lamMoiForm();
    }

    private void suaDoUong() {
        JTable table = view.getTable();
        DefaultTableModel model = view.getTableModel();

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần sửa!");
            return;
        }

        model.setValueAt(view.getTxtMaMon().getText().trim(), row, 1);
        model.setValueAt(view.getTxtTenMon().getText().trim(), row, 2);
        model.setValueAt(view.getCboLoaiDoUong().getSelectedItem(), row, 3);
        model.setValueAt(view.getTxtDonGia().getText().trim(), row, 4);
        model.setValueAt(view.getTxtDonViTinh().getText().trim(), row, 5);
        model.setValueAt(view.getCboTrangThai().getSelectedItem(), row, 6);

        JOptionPane.showMessageDialog(view, "Cập nhật thành công!");
    }

    private void xoaDoUong() {
        JTable table = view.getTable();
        DefaultTableModel model = view.getTableModel();

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa món này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            lamMoiForm();
        }
    }

    private void lamMoiForm() {
        view.getTxtMaMon().setText("");
        view.getTxtTenMon().setText("");
        view.getTxtDonGia().setText("");
        view.getTxtDonViTinh().setText("");
        view.getTxtTimKiem().setText("");
        view.getCboLoaiDoUong().setSelectedIndex(0);
        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        JTable table = view.getTable();
        DefaultTableModel model = view.getTableModel();

        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        view.getTxtMaMon().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenMon().setText(model.getValueAt(row, 2).toString());
        view.getCboLoaiDoUong().setSelectedItem(model.getValueAt(row, 3).toString());
        view.getTxtDonGia().setText(model.getValueAt(row, 4).toString());
        view.getTxtDonViTinh().setText(model.getValueAt(row, 5).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 6).toString());
    }

    private void timKiem() {
        DefaultTableModel model = view.getTableModel();
        JTable table = view.getTable();

        String keyword = view.getTxtTimKiem().getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên món cần tìm!");
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            String tenMon = model.getValueAt(i, 2).toString().toLowerCase();

            if (tenMon.contains(keyword)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                return;
            }
        }

        JOptionPane.showMessageDialog(view, "Không tìm thấy món!");
    }
}