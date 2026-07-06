package com.qlcafe.controller;

import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.NhanVien;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.employee.NhanVienPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;

public class NhanVienController {

    private final NhanVienPanel view;
    private final NhanVienDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public NhanVienController(NhanVienPanel view) {
        this.view = view;
        this.dao = new NhanVienDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("NHAN_VIEN_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("NHAN_VIEN_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("NHAN_VIEN_XOA"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("nhan_vien");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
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
                    nv.getNgaySinh() == null ? "" : nv.getNgaySinh().toString(),
                    nv.getSoDienThoai(),
                    nv.getEmail(),
                    nv.getDiaChi(),
                    nv.getChucVu(),
                    nv.getNgayVaoLam() == null ? "" : nv.getNgayVaoLam().toString(),
                    hienThiTrangThai(nv.getTrangThai())
            });
        }
    }

    private void themNhanVien() {
        String maNv = view.getTxtMaNV().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();
        String email = view.getTxtEmail().getText().trim();
        String soDienThoai = view.getTxtSoDienThoai().getText().trim();

        if (maNv.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhân viên và họ tên!");
            return;
        }

        if (dao.existsMaNv(maNv)) {
            JOptionPane.showMessageDialog(view, "Mã nhân viên đã tồn tại!");
            return;
        }

        if (dao.existsEmail(email, -1)) {
            JOptionPane.showMessageDialog(view, "Email đã tồn tại!");
            return;
        }

        if (dao.existsSoDienThoai(soDienThoai, -1)) {
            JOptionPane.showMessageDialog(view, "Số điện thoại đã tồn tại!");
            return;
        }

        NhanVien nv = layDuLieuTuForm();
        if (nv == null) return;

        boolean result = dao.insert(nv);

        if (result) {
            ghiNhatKy("Thêm nhân viên", 0, "Thêm nhân viên " + nv.getMaNv() + " - " + nv.getHoTen());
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

        NhanVien nv = layDuLieuTuForm();
        if (nv == null) return;

        int nhanVienId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );
        nv.setNhanVienId(nhanVienId);

        if (dao.existsMaNvKhacId(nv.getMaNv(), nhanVienId)) {
            JOptionPane.showMessageDialog(view, "Mã nhân viên đã tồn tại!");
            return;
        }

        if (dao.existsEmail(nv.getEmail(), nhanVienId)) {
            JOptionPane.showMessageDialog(view, "Email đã tồn tại!");
            return;
        }

        if (dao.existsSoDienThoai(nv.getSoDienThoai(), nhanVienId)) {
            JOptionPane.showMessageDialog(view, "Số điện thoại đã tồn tại!");
            return;
        }

        boolean result = dao.update(nv);

        if (result) {
            ghiNhatKy("Cập nhật nhân viên", nhanVienId, "Cập nhật nhân viên " + nv.getMaNv() + " - " + nv.getHoTen());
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

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.delete(nhanVienId);

        if (result) {
            ghiNhatKy("Xóa nhân viên", nhanVienId, "Xóa nhân viên ID " + nhanVienId);
            JOptionPane.showMessageDialog(view, "Xóa nhân viên thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Xóa thất bại! Có thể nhân viên đang liên kết với tài khoản hoặc hóa đơn."
            );
        }
    }

    private NhanVien layDuLieuTuForm() {
        String maNv = view.getTxtMaNV().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();

        if (maNv.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã nhân viên và họ tên!");
            return null;
        }

        NhanVien nv = new NhanVien();
        nv.setMaNv(maNv);
        nv.setHoTen(hoTen);
        nv.setGioiTinh(chuyenGioiTinhSangDB(view.getCboGioiTinh().getSelectedItem().toString()));
        nv.setNgaySinh(layNgayTuSpinner(view.getSpnNgaySinh()));
        nv.setSoDienThoai(view.getTxtSoDienThoai().getText().trim());
        nv.setEmail(view.getTxtEmail().getText().trim());
        nv.setDiaChi(view.getTxtDiaChi().getText().trim());
        nv.setChucVu(view.getTxtChucVu().getText().trim());
        nv.setNgayVaoLam(layNgayTuSpinner(view.getSpnNgayVaoLam()));
        nv.setTrangThai(chuyenTrangThaiSangDB(view.getCboTrangThai().getSelectedItem().toString()));

        return nv;
    }

    private LocalDate layNgayTuSpinner(JSpinner spinner) {
        java.util.Date d = (java.util.Date) spinner.getValue();
        return d.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
    }

    private void lamMoi() {
        view.getTxtMaNV().setText("");
        view.getTxtHoTen().setText("");
        view.getTxtSoDienThoai().setText("");
        view.getTxtEmail().setText("");
        view.getTxtDiaChi().setText("");
        view.getTxtChucVu().setText("");

        view.getCboGioiTinh().setSelectedIndex(0);
        view.getCboTrangThai().setSelectedIndex(0);
        view.getSpnNgaySinh().setValue(new java.util.Date());
        view.getSpnNgayVaoLam().setValue(new java.util.Date());
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaNV().setText(model.getValueAt(row, 1).toString());
        view.getTxtHoTen().setText(model.getValueAt(row, 2).toString());
        view.getCboGioiTinh().setSelectedItem(model.getValueAt(row, 3).toString());
        datGiaTriSpinner(view.getSpnNgaySinh(), model.getValueAt(row, 4).toString());
        view.getTxtSoDienThoai().setText(model.getValueAt(row, 5).toString());
        view.getTxtEmail().setText(model.getValueAt(row, 6).toString());
        view.getTxtDiaChi().setText(model.getValueAt(row, 7).toString());
        view.getTxtChucVu().setText(model.getValueAt(row, 8).toString());
        datGiaTriSpinner(view.getSpnNgayVaoLam(), model.getValueAt(row, 9).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 10).toString());
    }

    private void datGiaTriSpinner(JSpinner spinner, String ngayText) {
        if (ngayText == null || ngayText.isEmpty()) {
            spinner.setValue(new java.util.Date());
            return;
        }
        try {
            LocalDate ld = LocalDate.parse(ngayText);
            spinner.setValue(java.sql.Date.valueOf(ld));
        } catch (Exception ex) {
            spinner.setValue(new java.util.Date());
        }
    }

    private String chuyenGioiTinhSangDB(String gioiTinhUI) {
        return switch (gioiTinhUI) {
            case "Nam" -> "Nam";
            case "Nữ" -> "Nu";
            default -> "Khac";
        };
    }

    private String hienThiGioiTinh(String gioiTinhDB) {
        return switch (gioiTinhDB) {
            case "Nam" -> "Nam";
            case "Nu" -> "Nữ";
            default -> "Khác";
        };
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        return switch (trangThaiUI) {
            case "Đang làm" -> "DangLam";
            case "Nghỉ việc" -> "NghiViec";
            default -> "DangLam";
        };
    }

    private String hienThiTrangThai(String trangThaiDB) {
        return switch (trangThaiDB) {
            case "DangLam" -> "Đang làm";
            case "NghiViec" -> "Nghỉ việc";
            default -> "Đang làm";
        };
    }
}