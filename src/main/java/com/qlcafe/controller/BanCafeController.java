package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.view.table.BanCafePanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BanCafeController {

    private final BanCafePanel view;
    private final BanCafeDAO dao;

    public BanCafeController(BanCafePanel view) {
        this.view = view;
        this.dao = new BanCafeDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themBan());
        view.getBtnSua().addActionListener(e -> suaBan());
        view.getBtnXoa().addActionListener(e -> xoaBan());

        view.getBtnLamMoi().addActionListener(e -> {
            lamMoi();
            loadData();
        });

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<BanCafe> danhSach = dao.getAll();

        for (BanCafe ban : danhSach) {
            model.addRow(new Object[]{
                    ban.getBanId(),
                    ban.getMaBan(),
                    ban.getTenBan(),
                    ban.getKhuVuc(),
                    ban.getSucChua(),
                    hienThiTrangThai(ban.getTrangThai())
            });
        }
    }

    private void themBan() {
        String maBan = view.getTxtMaBan().getText().trim();
        String tenBan = view.getTxtTenBan().getText().trim();
        String khuVuc = view.getTxtKhuVuc().getText().trim();
        String sucChuaText = view.getTxtSucChua().getText().trim();

        if (maBan.isEmpty() || tenBan.isEmpty() || sucChuaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã bàn, tên bàn và sức chứa!");
            return;
        }

        int sucChua;
        try {
            sucChua = Integer.parseInt(sucChuaText);

            if (sucChua <= 0) {
                JOptionPane.showMessageDialog(view, "Sức chứa phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Sức chứa phải là số!");
            return;
        }

        BanCafe ban = new BanCafe();
        ban.setMaBan(maBan);
        ban.setTenBan(tenBan);
        ban.setKhuVuc(khuVuc);
        ban.setSucChua(sucChua);
        ban.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));

        boolean result = dao.insert(ban);

        if (result) {
            JOptionPane.showMessageDialog(view, "Thêm bàn thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm bàn thất bại!");
        }
    }

    private void suaBan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn cần sửa!");
            return;
        }

        String maBan = view.getTxtMaBan().getText().trim();
        String tenBan = view.getTxtTenBan().getText().trim();
        String khuVuc = view.getTxtKhuVuc().getText().trim();
        String sucChuaText = view.getTxtSucChua().getText().trim();

        if (maBan.isEmpty() || tenBan.isEmpty() || sucChuaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã bàn, tên bàn và sức chứa!");
            return;
        }

        int sucChua;
        try {
            sucChua = Integer.parseInt(sucChuaText);

            if (sucChua <= 0) {
                JOptionPane.showMessageDialog(view, "Sức chứa phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Sức chứa phải là số!");
            return;
        }

        int banId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        BanCafe ban = new BanCafe();
        ban.setBanId(banId);
        ban.setMaBan(maBan);
        ban.setTenBan(tenBan);
        ban.setKhuVuc(khuVuc);
        ban.setSucChua(sucChua);
        ban.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));

        boolean result = dao.update(ban);

        if (result) {
            JOptionPane.showMessageDialog(view, "Cập nhật bàn thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật bàn thất bại!");
        }
    }

    private void xoaBan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn cần xóa!");
            return;
        }

        int banId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa bàn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = dao.delete(banId);

            if (result) {
                JOptionPane.showMessageDialog(view, "Xóa bàn thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể bàn này đang liên kết với hóa đơn."
                );
            }
        }
    }

    private void lamMoi() {
        view.getTxtMaBan().setText("");
        view.getTxtTenBan().setText("");
        view.getTxtKhuVuc().setText("");
        view.getTxtSucChua().setText("");

        if (view.getCboTrangThai().getItemCount() > 0) {
            view.getCboTrangThai().setSelectedIndex(0);
        }

        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaBan().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenBan().setText(model.getValueAt(row, 2).toString());
        view.getTxtKhuVuc().setText(model.getValueAt(row, 3).toString());
        view.getTxtSucChua().setText(model.getValueAt(row, 4).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 5).toString());
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        switch (trangThaiUI) {
            case "Trống":
                return "Trong";
            case "Đang sử dụng":
                return "DangSuDung";
            case "Đặt trước":
                return "DaDatTruoc";
            default:
                return "Trong";
        }
    }

    private String hienThiTrangThai(String trangThaiDB) {
        switch (trangThaiDB) {
            case "Trong":
                return "Trống";
            case "DangSuDung":
                return "Đang sử dụng";
            case "DaDatTruoc":
                return "Đặt trước";
            default:
                return "Trống";
        }
    }
}