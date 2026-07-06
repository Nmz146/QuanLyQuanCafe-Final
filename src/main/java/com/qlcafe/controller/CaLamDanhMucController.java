package com.qlcafe.controller;

import com.qlcafe.dao.CaLamDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.CaLam;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.employee.CaLamDanhMucPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class CaLamDanhMucController {

    private final CaLamDanhMucPanel view;
    private final CaLamDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    private List<CaLam> danhSachDangHienThi;

    public CaLamDanhMucController(CaLamDanhMucPanel view) {
        this.view = view;
        this.dao = new CaLamDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("CA_LAM_QUAN_LY"));
        view.getBtnSua().setEnabled(Session.hasPermission("CA_LAM_QUAN_LY"));
        view.getBtnXoa().setEnabled(Session.hasPermission("CA_LAM_QUAN_LY"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("ca_lam");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themCaLam());
        view.getBtnSua().addActionListener(e -> suaCaLam());
        view.getBtnXoa().addActionListener(e -> xoaCaLam());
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
        danhSachDangHienThi = dao.getAll();

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (CaLam ca : danhSachDangHienThi) {
            model.addRow(new Object[]{
                    ca.getCaLamId(),
                    ca.getTenCa(),
                    ca.getGioBatDau(),
                    ca.getGioKetThuc()
            });
        }
    }

    private void themCaLam() {
        String tenCa = view.getTxtTenCa().getText().trim();

        if (tenCa.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên ca!");
            return;
        }

        if (dao.existsTenCa(tenCa)) {
            JOptionPane.showMessageDialog(view, "Tên ca đã tồn tại!");
            return;
        }

        LocalTime gioBatDau = layGioTuSpinner(view.getSpnGioBatDau());
        LocalTime gioKetThuc = layGioTuSpinner(view.getSpnGioKetThuc());

        if (!gioBatDau.isBefore(gioKetThuc)) {
            JOptionPane.showMessageDialog(view, "Giờ bắt đầu phải trước giờ kết thúc!");
            return;
        }

        CaLam ca = new CaLam();
        ca.setTenCa(tenCa);
        ca.setGioBatDau(gioBatDau);
        ca.setGioKetThuc(gioKetThuc);

        boolean result = dao.insert(ca);

        if (result) {
            ghiNhatKy("Thêm ca làm", 0, "Thêm ca làm " + tenCa);
            JOptionPane.showMessageDialog(view, "Thêm ca làm thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm ca làm thất bại!");
        }
    }

    private void suaCaLam() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn ca làm cần sửa!");
            return;
        }

        String tenCa = view.getTxtTenCa().getText().trim();
        if (tenCa.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên ca!");
            return;
        }

        int caLamId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsTenCaKhacId(tenCa, caLamId)) {
            JOptionPane.showMessageDialog(view, "Tên ca đã tồn tại!");
            return;
        }

        LocalTime gioBatDau = layGioTuSpinner(view.getSpnGioBatDau());
        LocalTime gioKetThuc = layGioTuSpinner(view.getSpnGioKetThuc());

        if (!gioBatDau.isBefore(gioKetThuc)) {
            JOptionPane.showMessageDialog(view, "Giờ bắt đầu phải trước giờ kết thúc!");
            return;
        }

        CaLam ca = new CaLam();
        ca.setCaLamId(caLamId);
        ca.setTenCa(tenCa);
        ca.setGioBatDau(gioBatDau);
        ca.setGioKetThuc(gioKetThuc);

        boolean result = dao.update(ca);

        if (result) {
            ghiNhatKy("Cập nhật ca làm", caLamId, "Cập nhật ca làm " + tenCa);
            JOptionPane.showMessageDialog(view, "Cập nhật ca làm thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật ca làm thất bại!");
        }
    }

    private void xoaCaLam() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn ca làm cần xóa!");
            return;
        }

        int caLamId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa ca làm này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.delete(caLamId);

        if (result) {
            ghiNhatKy("Xóa ca làm", caLamId, "Xóa ca làm ID " + caLamId);
            JOptionPane.showMessageDialog(view, "Xóa ca làm thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Xóa thất bại! Có thể ca làm này đang được sử dụng trong phân ca."
            );
        }
    }

    private void lamMoi() {
        view.getTxtTenCa().setText("");
        view.getSpnGioBatDau().setValue(new Date());
        view.getSpnGioKetThuc().setValue(new Date());
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row < 0 || row >= danhSachDangHienThi.size()) return;

        CaLam ca = danhSachDangHienThi.get(row);
        view.getTxtTenCa().setText(ca.getTenCa());
        datGioVaoSpinner(view.getSpnGioBatDau(), ca.getGioBatDau());
        datGioVaoSpinner(view.getSpnGioKetThuc(), ca.getGioKetThuc());
    }

    private LocalTime layGioTuSpinner(JSpinner spinner) {
        Date d = (Date) spinner.getValue();
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalTime()
                .withSecond(0).withNano(0);
    }

    private void datGioVaoSpinner(JSpinner spinner, LocalTime gio) {
        if (gio == null) return;
        Date d = Date.from(gio.atDate(java.time.LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant());
        spinner.setValue(d);
    }
}
