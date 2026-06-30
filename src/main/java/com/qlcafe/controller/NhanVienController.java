package com.qlcafe.controller;

import com.qlcafe.view.employee.NhanVienPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class NhanVienController {

    private final NhanVienPanel view;

    public NhanVienController(NhanVienPanel view) {
        this.view = view;
        initEvents();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themNhanVien());
        view.getBtnSua().addActionListener(e -> suaNhanVien());
        view.getBtnXoa().addActionListener(e -> xoaNhanVien());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void themNhanVien() {
        String maNV = view.getTxtMaNV().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();

        if (maNV.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhân viên và họ tên!");
            return;
        }

        DefaultTableModel model = view.getTableModel();
        int id = model.getRowCount() + 1;

        model.addRow(new Object[]{
                id,
                maNV,
                hoTen,
                view.getCboGioiTinh().getSelectedItem(),
                view.getTxtSoDienThoai().getText().trim(),
                view.getTxtEmail().getText().trim(),
                view.getTxtChucVu().getText().trim(),
                view.getCboTrangThai().getSelectedItem()
        });

        lamMoi();
    }

    private void suaNhanVien() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần sửa!");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        model.setValueAt(view.getTxtMaNV().getText().trim(), row, 1);
        model.setValueAt(view.getTxtHoTen().getText().trim(), row, 2);
        model.setValueAt(view.getCboGioiTinh().getSelectedItem(), row, 3);
        model.setValueAt(view.getTxtSoDienThoai().getText().trim(), row, 4);
        model.setValueAt(view.getTxtEmail().getText().trim(), row, 5);
        model.setValueAt(view.getTxtChucVu().getText().trim(), row, 6);
        model.setValueAt(view.getCboTrangThai().getSelectedItem(), row, 7);

        JOptionPane.showMessageDialog(view, "Cập nhật thành công!");
    }

    private void xoaNhanVien() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa nhân viên này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            view.getTableModel().removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        view.getTxtMaNV().setText("");
        view.getTxtHoTen().setText("");
        view.getTxtSoDienThoai().setText("");
        view.getTxtEmail().setText("");
        view.getTxtChucVu().setText("");
        view.getCboGioiTinh().setSelectedIndex(0);
        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaNV().setText(model.getValueAt(row, 1).toString());
        view.getTxtHoTen().setText(model.getValueAt(row, 2).toString());
        view.getCboGioiTinh().setSelectedItem(model.getValueAt(row, 3).toString());
        view.getTxtSoDienThoai().setText(model.getValueAt(row, 4).toString());
        view.getTxtEmail().setText(model.getValueAt(row, 5).toString());
        view.getTxtChucVu().setText(model.getValueAt(row, 6).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 7).toString());
    }
}