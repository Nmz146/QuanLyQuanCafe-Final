package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.table.BanCafePanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BanCafeController {

    private final BanCafePanel view;
    private final BanCafeDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public BanCafeController(BanCafePanel view) {
        this.view = view;
        this.dao = new BanCafeDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("BAN_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("BAN_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("BAN_XOA"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("ban_cafe");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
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

        if (!kiemTraDuLieuBatBuoc(maBan, tenBan, sucChuaText)) {
            return;
        }

        if (dao.existsMaBan(maBan)) {
            JOptionPane.showMessageDialog(view, "Mã bàn đã tồn tại!");
            return;
        }

        Integer sucChua = chuyenSucChua(sucChuaText);
        if (sucChua == null) {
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
            ghiNhatKy("Thêm bàn", 0, "Thêm bàn " + ban.getMaBan() + " - " + ban.getTenBan());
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

        if (!kiemTraDuLieuBatBuoc(maBan, tenBan, sucChuaText)) {
            return;
        }

        Integer sucChua = chuyenSucChua(sucChuaText);
        if (sucChua == null) {
            return;
        }

        int banId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsMaBanKhacId(maBan, banId)) {
            JOptionPane.showMessageDialog(view, "Mã bàn đã tồn tại!");
            return;
        }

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
            ghiNhatKy("Cập nhật bàn", banId, "Cập nhật bàn " + ban.getMaBan() + " - " + ban.getTenBan());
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

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        boolean result = dao.delete(banId);

        if (result) {
            ghiNhatKy("Xóa bàn", banId, "Xóa bàn ID " + banId);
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

    private boolean kiemTraDuLieuBatBuoc(String maBan, String tenBan, String sucChuaText) {
        if (maBan.isEmpty() || tenBan.isEmpty() || sucChuaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã bàn, tên bàn và sức chứa!");
            return false;
        }

        return true;
    }

    private Integer chuyenSucChua(String sucChuaText) {
        try {
            int sucChua = Integer.parseInt(sucChuaText);

            if (sucChua <= 0) {
                JOptionPane.showMessageDialog(view, "Sức chứa phải lớn hơn 0!");
                return null;
            }

            return sucChua;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Sức chứa phải là số!");
            return null;
        }
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        return switch (trangThaiUI) {
            case "Trống" -> "Trong";
            case "Đang sử dụng" -> "DangSuDung";
            case "Đặt trước" -> "DaDatTruoc";
            default -> "Trong";
        };
    }

    private String hienThiTrangThai(String trangThaiDB) {
        return switch (trangThaiDB) {
            case "Trong" -> "Trống";
            case "DangSuDung" -> "Đang sử dụng";
            case "DaDatTruoc" -> "Đặt trước";
            default -> "Trống";
        };
    }
}