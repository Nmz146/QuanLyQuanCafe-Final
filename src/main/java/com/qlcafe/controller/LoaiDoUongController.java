package com.qlcafe.controller;

import com.qlcafe.dao.LoaiDoUongDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.DoUongDataBus;
import com.qlcafe.util.Session;
import com.qlcafe.view.menu.LoaiDoUongPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class LoaiDoUongController {

    private final LoaiDoUongPanel view;
    private final LoaiDoUongDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public LoaiDoUongController(LoaiDoUongPanel view) {
        this.view = view;
        this.dao = new LoaiDoUongDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("LOAI_DO_UONG_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("LOAI_DO_UONG_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("LOAI_DO_UONG_XOA"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("loai_do_uong");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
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
        view.getBtnReset().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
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
            ghiNhatKy("Thêm loại đồ uống", 0, "Thêm loại đồ uống " + tenLoai);
            JOptionPane.showMessageDialog(view, "Thêm loại đồ uống thành công!");
            loadData();
            lamMoi();
            DoUongDataBus.thongBaoThayDoi();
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
            ghiNhatKy("Cập nhật loại đồ uống", loaiId, "Cập nhật loại đồ uống " + tenLoai);
            JOptionPane.showMessageDialog(view, "Cập nhật loại đồ uống thành công!");
            loadData();
            lamMoi();
            DoUongDataBus.thongBaoThayDoi();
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
                ghiNhatKy("Xóa loại đồ uống", loaiId, "Xóa loại đồ uống ID " + loaiId);
                JOptionPane.showMessageDialog(view, "Xóa loại đồ uống thành công!");
                loadData();
                lamMoi();
                DoUongDataBus.thongBaoThayDoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể loại này đang được sử dụng bởi món đồ uống."
                );
            }
        }
    }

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