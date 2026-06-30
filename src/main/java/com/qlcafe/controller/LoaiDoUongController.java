package com.qlcafe.controller;

import com.qlcafe.view.menu.LoaiDoUongPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LoaiDoUongController {

    private final LoaiDoUongPanel view;

    public LoaiDoUongController(LoaiDoUongPanel view) {
        this.view = view;
        initEvents();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themLoai());
        view.getBtnSua().addActionListener(e -> suaLoai());
        view.getBtnXoa().addActionListener(e -> xoaLoai());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void themLoai() {
        String tenLoai = view.getTxtTenLoai().getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên loại!");
            return;
        }

        DefaultTableModel model = view.getTableModel();
        int id = model.getRowCount() + 1;
        model.addRow(new Object[]{id, tenLoai});
        lamMoi();
    }

    private void suaLoai() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại cần sửa!");
            return;
        }

        String tenLoai = view.getTxtTenLoai().getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Tên loại không được rỗng!");
            return;
        }

        view.getTableModel().setValueAt(tenLoai, row, 1);
        JOptionPane.showMessageDialog(view, "Cập nhật thành công!");
    }

    private void xoaLoai() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa loại này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            view.getTableModel().removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        view.getTxtTenLoai().setText("");
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) return;

        view.getTxtTenLoai().setText(
                view.getTableModel().getValueAt(row, 1).toString()
        );
    }
}