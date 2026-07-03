package com.qlcafe.controller;

import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.model.NhanVien;
import com.qlcafe.view.employee.NhanVienPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class NhanVienController {

    private final NhanVienPanel view;
    private final NhanVienDAO dao;

    public NhanVienController(NhanVienPanel view) {
        this.view = view;
        this.dao = new NhanVienDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themNhanVien());
        view.getBtnSua().addActionListener(e -> suaNhanVien());
        view.getBtnXoa().addActionListener(e -> xoaNhanVien());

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

        List<NhanVien> danhSach = dao.getAll();

        for (NhanVien nv : danhSach) {
            model.addRow(new Object[]{
                    nv.getNhanVienId(),
                    nv.getMaNv(),
                    nv.getHoTen(),
                    hienThiGioiTinh(nv.getGioiTinh()),
                    nv.getSoDienThoai(),
                    nv.getEmail(),
                    nv.getChucVu(),
                    hienThiTrangThai(nv.getTrangThai())
            });
        }
    }

    private void themNhanVien() {
        String maNV = view.getTxtMaNV().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();
        String soDienThoai = view.getTxtSoDienThoai().getText().trim();
        String email = view.getTxtEmail().getText().trim();
        String chucVu = view.getTxtChucVu().getText().trim();

        if (maNV.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhân viên và họ tên!");
            return;
        }

        NhanVien nv = new NhanVien();
        nv.setMaNv(maNV);
        nv.setHoTen(hoTen);
        nv.setGioiTinh(chuyenGioiTinhSangDB(
                view.getCboGioiTinh().getSelectedItem().toString()
        ));
        nv.setSoDienThoai(soDienThoai);
        nv.setEmail(email);
        nv.setChucVu(chucVu);
        nv.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));

        boolean result = dao.insert(nv);

        if (result) {
            JOptionPane.showMessageDialog(view, "Thêm nhân viên thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm nhân viên thất bại!");
        }
    }

    private void suaNhanVien() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần sửa!");
            return;
        }

        String maNV = view.getTxtMaNV().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();
        String soDienThoai = view.getTxtSoDienThoai().getText().trim();
        String email = view.getTxtEmail().getText().trim();
        String chucVu = view.getTxtChucVu().getText().trim();

        if (maNV.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhân viên và họ tên!");
            return;
        }

        int nhanVienId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        NhanVien nv = new NhanVien();
        nv.setNhanVienId(nhanVienId);
        nv.setMaNv(maNV);
        nv.setHoTen(hoTen);
        nv.setGioiTinh(chuyenGioiTinhSangDB(
                view.getCboGioiTinh().getSelectedItem().toString()
        ));
        nv.setSoDienThoai(soDienThoai);
        nv.setEmail(email);
        nv.setChucVu(chucVu);
        nv.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));

        boolean result = dao.update(nv);

        if (result) {
            JOptionPane.showMessageDialog(view, "Cập nhật nhân viên thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật nhân viên thất bại!");
        }
    }

    private void xoaNhanVien() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần xóa!");
            return;
        }

        int nhanVienId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa nhân viên này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = dao.delete(nhanVienId);

            if (result) {
                JOptionPane.showMessageDialog(view, "Xóa nhân viên thành công!");
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể nhân viên này đang liên kết với tài khoản hoặc hóa đơn."
                );
            }
        }
    }

    private void lamMoi() {
        view.getTxtMaNV().setText("");
        view.getTxtHoTen().setText("");
        view.getTxtSoDienThoai().setText("");
        view.getTxtEmail().setText("");
        view.getTxtChucVu().setText("");

        if (view.getCboGioiTinh().getItemCount() > 0) {
            view.getCboGioiTinh().setSelectedIndex(0);
        }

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

        view.getTxtMaNV().setText(model.getValueAt(row, 1).toString());
        view.getTxtHoTen().setText(model.getValueAt(row, 2).toString());
        view.getCboGioiTinh().setSelectedItem(model.getValueAt(row, 3).toString());
        view.getTxtSoDienThoai().setText(model.getValueAt(row, 4).toString());
        view.getTxtEmail().setText(model.getValueAt(row, 5).toString());
        view.getTxtChucVu().setText(model.getValueAt(row, 6).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 7).toString());
    }

    private String chuyenGioiTinhSangDB(String gioiTinhUI) {
        switch (gioiTinhUI) {
            case "Nam":
                return "Nam";
            case "Nữ":
                return "Nu";
            case "Khác":
                return "Khac";
            default:
                return "Khac";
        }
    }

    private String hienThiGioiTinh(String gioiTinhDB) {
        switch (gioiTinhDB) {
            case "Nam":
                return "Nam";
            case "Nu":
                return "Nữ";
            case "Khac":
                return "Khác";
            default:
                return "Khác";
        }
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        switch (trangThaiUI) {
            case "Đang làm":
                return "DangLam";
            case "Nghỉ việc":
                return "NghiViec";
            default:
                return "DangLam";
        }
    }

    private String hienThiTrangThai(String trangThaiDB) {
        switch (trangThaiDB) {
            case "DangLam":
                return "Đang làm";
            case "NghiViec":
                return "Nghỉ việc";
            default:
                return "Đang làm";
        }
    }
}