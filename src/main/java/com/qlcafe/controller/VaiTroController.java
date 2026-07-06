package com.qlcafe.controller;

import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.VaiTroDAO;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.VaiTro;
import com.qlcafe.util.Session;
import com.qlcafe.view.account.VaiTroPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VaiTroController {

    private final VaiTroPanel view;
    private final VaiTroDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public VaiTroController(VaiTroPanel view) {
        this.view = view;
        this.dao = new VaiTroDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        loadData();
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("vai_tro");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themVaiTro());
        view.getBtnSua().addActionListener(e -> suaVaiTro());
        view.getBtnXoa().addActionListener(e -> xoaVaiTro());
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

        List<VaiTro> danhSach = dao.getAll();

        for (VaiTro vt : danhSach) {
            model.addRow(new Object[]{
                    vt.getVaiTroId(),
                    vt.getTenVaiTro(),
                    vt.getMoTa()
            });
        }
    }

    private void themVaiTro() {
        String tenVaiTro = view.getTxtTenVaiTro().getText().trim();
        String moTa = view.getTxtMoTa().getText().trim();

        if (tenVaiTro.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên vai trò!");
            return;
        }

        if (dao.existsTenVaiTro(tenVaiTro)) {
            JOptionPane.showMessageDialog(view, "Tên vai trò đã tồn tại!");
            return;
        }

        VaiTro vt = new VaiTro();
        vt.setTenVaiTro(tenVaiTro);
        vt.setMoTa(moTa);

        boolean result = dao.insert(vt);

        if (result) {
            ghiNhatKy("Thêm vai trò", 0, "Thêm vai trò " + tenVaiTro);
            JOptionPane.showMessageDialog(view, "Thêm vai trò thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm vai trò thất bại!");
        }
    }

    private void suaVaiTro() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò cần sửa!");
            return;
        }

        String tenVaiTro = view.getTxtTenVaiTro().getText().trim();
        String moTa = view.getTxtMoTa().getText().trim();

        if (tenVaiTro.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên vai trò!");
            return;
        }

        int vaiTroId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsTenVaiTroKhacId(tenVaiTro, vaiTroId)) {
            JOptionPane.showMessageDialog(view, "Tên vai trò đã tồn tại!");
            return;
        }

        VaiTro vt = new VaiTro();
        vt.setVaiTroId(vaiTroId);
        vt.setTenVaiTro(tenVaiTro);
        vt.setMoTa(moTa);

        boolean result = dao.update(vt);

        if (result) {
            ghiNhatKy("Cập nhật vai trò", vaiTroId, "Cập nhật vai trò " + tenVaiTro);
            JOptionPane.showMessageDialog(view, "Cập nhật vai trò thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật vai trò thất bại!");
        }
    }

    private void xoaVaiTro() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò cần xóa!");
            return;
        }

        int vaiTroId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa vai trò này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.delete(vaiTroId);

        if (result) {
            ghiNhatKy("Xóa vai trò", vaiTroId, "Xóa vai trò ID " + vaiTroId);
            JOptionPane.showMessageDialog(view, "Xóa vai trò thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Xóa thất bại! Có thể vai trò đang được gán cho tài khoản."
            );
        }
    }

    private void timKiem() {
        String keyword = view.getTxtTimKiem().getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<VaiTro> danhSach = dao.getAll();
        for (VaiTro vt : danhSach) {
            if (vt.getTenVaiTro().toLowerCase().contains(keyword.toLowerCase())
                    || (vt.getMoTa() != null && vt.getMoTa().toLowerCase().contains(keyword.toLowerCase()))) {
                model.addRow(new Object[]{
                        vt.getVaiTroId(),
                        vt.getTenVaiTro(),
                        vt.getMoTa()
                });
            }
        }
    }

    private void lamMoi() {
        view.getTxtTenVaiTro().setText("");
        view.getTxtMoTa().setText("");
        view.getTxtTimKiem().setText("");
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();
        view.getTxtTenVaiTro().setText(model.getValueAt(row, 1).toString());
        Object moTa = model.getValueAt(row, 2);
        view.getTxtMoTa().setText(moTa == null ? "" : moTa.toString());
    }
}
