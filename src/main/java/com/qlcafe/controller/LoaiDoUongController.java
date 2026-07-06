package com.qlcafe.controller;

import com.qlcafe.dao.LoaiDoUongDAO;
import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.view.menu.LoaiDoUongPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LoaiDoUongController {

    private final LoaiDoUongPanel view;
    private final LoaiDoUongDAO dao;

    public LoaiDoUongController(LoaiDoUongPanel view) {
        this.view = view;
        this.dao = new LoaiDoUongDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themLoai());
        view.getBtnSua().addActionListener(e -> suaLoai());
        view.getBtnXoa().addActionListener(e -> xoaLoai());
        view.getBtnLamMoi().addActionListener(e -> {
            lamMoi();
            loadData();
        });
        view.getBtnTim().addActionListener(e -> timKiem());
        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<LoaiDoUong> danhSach = dao.getAll();

        for (LoaiDoUong loai : danhSach) {
            model.addRow(new Object[]{
                    loai.getLoaiId(),
                    loai.getTenLoai()
            });
        }
    }

    private void themLoai() {
        String tenLoai = view.getTxtTenLoai().getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên loại!");
            return;
        }

        if (dao.existsByName(tenLoai)) {
            JOptionPane.showMessageDialog(view, "Tên loại đồ uống đã tồn tại!");
            return;
        }

        LoaiDoUong loai = new LoaiDoUong();
        loai.setTenLoai(tenLoai);

        boolean result = dao.insert(loai);

        if (result) {
            JOptionPane.showMessageDialog(view, "Thêm loại đồ uống thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Lỗi");
        }
    }

    private void suaLoai() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại cần sửa!");
            return;
        }

        String tenLoai = view.getTxtTenLoai().getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Tên loại không được để trống!");
            return;
        }

        int loaiId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsByNameKhacId(tenLoai, loaiId)) {
            JOptionPane.showMessageDialog(view, "Tên loại đồ uống đã tồn tại!");
            return;
        }

        LoaiDoUong loai = new LoaiDoUong();
        loai.setLoaiId(loaiId);
        loai.setTenLoai(tenLoai);

        boolean result = dao.update(loai);

        if (result) {
            JOptionPane.showMessageDialog(view, "Cập nhật loại đồ uống thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Lỗi");
        }
    }

    private void xoaLoai() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại cần xóa!");
            return;
        }

        int loaiId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa loại đồ uống này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = dao.delete(loaiId);

            if (result) {
                JOptionPane.showMessageDialog(view, "Xóa loại đồ uống thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể loại này đang được sử dụng bởi món đồ uống."
                );
            }
        }
    }

//    private void lamMoi() {
//        view.getTxtTenLoai().setText("");
//        view.getTable().clearSelection();
//    }
    private void lamMoi() {
        view.getTxtTenLoai().setText("");
        view.getTxtTimKiem().setText("");
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        String tenLoai = view.getTableModel().getValueAt(row, 1).toString();
        view.getTxtTenLoai().setText(tenLoai);
    }
    private void timKiem() {
        String keyword = view.getTxtTimKiem().getText().trim();

        if (keyword.isEmpty()) {
            loadData();
            return;
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<LoaiDoUong> danhSach = dao.search(keyword);

        for (LoaiDoUong loai : danhSach) {
            model.addRow(new Object[]{
                    loai.getLoaiId(),
                    loai.getTenLoai()
            });
        }
    }
}