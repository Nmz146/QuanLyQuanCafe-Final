package com.qlcafe.controller;

import com.qlcafe.view.table.BanCafePanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BanCafeController {

    private final BanCafePanel view;

    public BanCafeController(BanCafePanel view) {
        this.view = view;
        initEvents();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themBan());
        view.getBtnSua().addActionListener(e -> suaBan());
        view.getBtnXoa().addActionListener(e -> xoaBan());
        view.getBtnLamMoi().addActionListener(e -> lamMoi());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void themBan() {
        String maBan = view.getTxtMaBan().getText().trim();
        String tenBan = view.getTxtTenBan().getText().trim();
        String sucChua = view.getTxtSucChua().getText().trim();

        if (maBan.isEmpty() || tenBan.isEmpty() || sucChua.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã bàn, tên bàn và sức chứa!");
            return;
        }

        DefaultTableModel model = view.getTableModel();
        int id = model.getRowCount() + 1;

        model.addRow(new Object[]{
                id,
                maBan,
                tenBan,
                view.getTxtKhuVuc().getText().trim(),
                sucChua,
                view.getCboTrangThai().getSelectedItem()
        });

        lamMoi();
    }

    private void suaBan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn cần sửa!");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        model.setValueAt(view.getTxtMaBan().getText().trim(), row, 1);
        model.setValueAt(view.getTxtTenBan().getText().trim(), row, 2);
        model.setValueAt(view.getTxtKhuVuc().getText().trim(), row, 3);
        model.setValueAt(view.getTxtSucChua().getText().trim(), row, 4);
        model.setValueAt(view.getCboTrangThai().getSelectedItem(), row, 5);

        JOptionPane.showMessageDialog(view, "Cập nhật thành công!");
    }

    private void xoaBan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa bàn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            view.getTableModel().removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        view.getTxtMaBan().setText("");
        view.getTxtTenBan().setText("");
        view.getTxtKhuVuc().setText("");
        view.getTxtSucChua().setText("");
        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaBan().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenBan().setText(model.getValueAt(row, 2).toString());
        view.getTxtKhuVuc().setText(model.getValueAt(row, 3).toString());
        view.getTxtSucChua().setText(model.getValueAt(row, 4).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 5).toString());
    }
}