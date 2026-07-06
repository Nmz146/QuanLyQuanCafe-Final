package com.qlcafe.controller;

import com.qlcafe.dao.NhaCungCapDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.NhaCungCap;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.supplier.NhaCungCapPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class NhaCungCapController {

    private final NhaCungCapPanel view;
    private final NhaCungCapDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public NhaCungCapController(NhaCungCapPanel view) {
        this.view = view;
        this.dao = new NhaCungCapDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("KHO_NHA_CUNG_CAP_QUAN_LY"));
        view.getBtnSua().setEnabled(Session.hasPermission("KHO_NHA_CUNG_CAP_QUAN_LY"));
        view.getBtnXoa().setEnabled(Session.hasPermission("KHO_NHA_CUNG_CAP_QUAN_LY"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("nha_cung_cap");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themNhaCungCap());
        view.getBtnSua().addActionListener(e -> suaNhaCungCap());
        view.getBtnXoa().addActionListener(e -> xoaNhaCungCap());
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

        List<NhaCungCap> danhSach = dao.getAll();

        for (NhaCungCap ncc : danhSach) {
            model.addRow(new Object[]{
                    ncc.getNhaCungCapId(),
                    ncc.getMaNcc(),
                    ncc.getTenNcc(),
                    ncc.getSoDienThoai(),
                    ncc.getEmail(),
                    ncc.getDiaChi()
            });
        }
    }

    private void themNhaCungCap() {
        String maNcc = view.getTxtMaNcc().getText().trim();
        String tenNcc = view.getTxtTenNcc().getText().trim();
        String soDienThoai = view.getTxtSoDienThoai().getText().trim();
        String email = view.getTxtEmail().getText().trim();
        String diaChi = view.getTxtDiaChi().getText().trim();

        if (maNcc.isEmpty() || tenNcc.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhà cung cấp và tên nhà cung cấp!");
            return;
        }

        if (dao.existsMaNcc(maNcc)) {
            JOptionPane.showMessageDialog(view, "Mã nhà cung cấp đã tồn tại!");
            return;
        }

        NhaCungCap ncc = new NhaCungCap();
        ncc.setMaNcc(maNcc);
        ncc.setTenNcc(tenNcc);
        ncc.setSoDienThoai(soDienThoai);
        ncc.setEmail(email);
        ncc.setDiaChi(diaChi);

        boolean result = dao.insert(ncc);

        if (result) {
            ghiNhatKy("Thêm nhà cung cấp", 0, "Thêm nhà cung cấp " + maNcc + " - " + tenNcc);
            JOptionPane.showMessageDialog(view, "Thêm nhà cung cấp thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm nhà cung cấp thất bại!");
        }
    }

    private void suaNhaCungCap() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhà cung cấp cần sửa!");
            return;
        }

        String maNcc = view.getTxtMaNcc().getText().trim();
        String tenNcc = view.getTxtTenNcc().getText().trim();
        String soDienThoai = view.getTxtSoDienThoai().getText().trim();
        String email = view.getTxtEmail().getText().trim();
        String diaChi = view.getTxtDiaChi().getText().trim();

        if (maNcc.isEmpty() || tenNcc.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhà cung cấp và tên nhà cung cấp!");
            return;
        }

        int nhaCungCapId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsMaNccKhacId(maNcc, nhaCungCapId)) {
            JOptionPane.showMessageDialog(view, "Mã nhà cung cấp đã tồn tại!");
            return;
        }

        NhaCungCap ncc = new NhaCungCap();
        ncc.setNhaCungCapId(nhaCungCapId);
        ncc.setMaNcc(maNcc);
        ncc.setTenNcc(tenNcc);
        ncc.setSoDienThoai(soDienThoai);
        ncc.setEmail(email);
        ncc.setDiaChi(diaChi);

        boolean result = dao.update(ncc);

        if (result) {
            ghiNhatKy("Cập nhật nhà cung cấp", nhaCungCapId, "Cập nhật nhà cung cấp " + maNcc + " - " + tenNcc);
            JOptionPane.showMessageDialog(view, "Cập nhật nhà cung cấp thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật nhà cung cấp thất bại!");
        }
    }

    private void xoaNhaCungCap() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhà cung cấp cần xóa!");
            return;
        }

        int nhaCungCapId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa nhà cung cấp này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = dao.delete(nhaCungCapId);

            if (result) {
                ghiNhatKy("Xóa nhà cung cấp", nhaCungCapId, "Xóa nhà cung cấp ID " + nhaCungCapId);
                JOptionPane.showMessageDialog(view, "Xóa nhà cung cấp thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể nhà cung cấp đang liên kết với phiếu nhập."
                );
            }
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

        List<NhaCungCap> danhSach = dao.search(keyword);

        for (NhaCungCap ncc : danhSach) {
            model.addRow(new Object[]{
                    ncc.getNhaCungCapId(),
                    ncc.getMaNcc(),
                    ncc.getTenNcc(),
                    ncc.getSoDienThoai(),
                    ncc.getEmail(),
                    ncc.getDiaChi()
            });
        }
    }

    private void lamMoi() {
        view.getTxtMaNcc().setText("");
        view.getTxtTenNcc().setText("");
        view.getTxtSoDienThoai().setText("");
        view.getTxtEmail().setText("");
        view.getTxtDiaChi().setText("");
        view.getTxtTimKiem().setText("");
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaNcc().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenNcc().setText(model.getValueAt(row, 2).toString());
        view.getTxtSoDienThoai().setText(safeToString(model.getValueAt(row, 3)));
        view.getTxtEmail().setText(safeToString(model.getValueAt(row, 4)));
        view.getTxtDiaChi().setText(safeToString(model.getValueAt(row, 5)));
    }

    private String safeToString(Object value) {
        return value == null ? "" : value.toString();
    }
}
