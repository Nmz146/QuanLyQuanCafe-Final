package com.qlcafe.controller;

import com.qlcafe.dao.KhachHangDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.KhachHang;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.customer.KhachHangPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class KhachHangController {

    private static final DateTimeFormatter NGAY_DANG_KY_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final KhachHangPanel view;
    private final KhachHangDAO dao;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public KhachHangController(KhachHangPanel view) {
        this.view = view;
        this.dao = new KhachHangDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("KHACH_HANG_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("KHACH_HANG_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("KHACH_HANG_XOA"));
        view.getBtnTimKiem().setEnabled(Session.hasPermission("KHACH_HANG_TIM_KIEM"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("khach_hang");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themKhachHang());
        view.getBtnSua().addActionListener(e -> suaKhachHang());
        view.getBtnXoa().addActionListener(e -> xoaKhachHang());
        view.getBtnLamMoi().addActionListener(e -> {
            lamMoiForm();
            loadData();
        });
        view.getBtnTimKiem().addActionListener(e -> timKiem());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<KhachHang> danhSach = dao.getAll();

        for (KhachHang kh : danhSach) {
            model.addRow(taoDong(kh));
        }
    }

    private void themKhachHang() {
        String maKhachHang = view.getTxtMaKhachHang().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();

        if (maKhachHang.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã khách hàng và họ tên!");
            return;
        }

        if (dao.existsMaKhachHang(maKhachHang)) {
            JOptionPane.showMessageDialog(view, "Mã khách hàng đã tồn tại!");
            return;
        }

        KhachHang kh = layDuLieuTuForm();

        boolean result = dao.insert(kh);

        if (result) {
            ghiNhatKy("Thêm khách hàng", 0, "Thêm khách hàng " + maKhachHang + " - " + hoTen);
            JOptionPane.showMessageDialog(view, "Thêm khách hàng thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm khách hàng thất bại!");
        }
    }

    private void suaKhachHang() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn khách hàng cần sửa!");
            return;
        }

        String maKhachHang = view.getTxtMaKhachHang().getText().trim();
        String hoTen = view.getTxtHoTen().getText().trim();

        if (maKhachHang.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã khách hàng và họ tên!");
            return;
        }

        int khachHangId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsMaKhachHangKhacId(maKhachHang, khachHangId)) {
            JOptionPane.showMessageDialog(view, "Mã khách hàng đã tồn tại!");
            return;
        }

        KhachHang kh = layDuLieuTuForm();
        kh.setKhachHangId(khachHangId);

        boolean result = dao.update(kh);

        if (result) {
            ghiNhatKy("Cập nhật khách hàng", khachHangId, "Cập nhật khách hàng " + maKhachHang + " - " + hoTen);
            JOptionPane.showMessageDialog(view, "Cập nhật khách hàng thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật khách hàng thất bại!");
        }
    }

    private void xoaKhachHang() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn khách hàng cần xóa!");
            return;
        }

        int khachHangId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa khách hàng này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            boolean result = dao.delete(khachHangId);

            if (result) {
                ghiNhatKy("Xóa khách hàng", khachHangId, "Xóa khách hàng ID " + khachHangId);
                JOptionPane.showMessageDialog(view, "Xóa khách hàng thành công!");
                loadData();
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(view, "Xóa thất bại!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    view,
                    "Xóa thất bại! Có thể khách hàng này đang liên kết với hóa đơn."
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

        List<KhachHang> danhSach = dao.search(keyword);

        if (danhSach.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Không tìm thấy khách hàng!");
            return;
        }

        for (KhachHang kh : danhSach) {
            model.addRow(taoDong(kh));
        }
    }

    private Object[] taoDong(KhachHang kh) {
        LocalDateTime ngayDangKy = kh.getNgayDangKy();

        return new Object[]{
                kh.getKhachHangId(),
                kh.getMaKhachHang(),
                kh.getHoTen(),
                kh.getSoDienThoai(),
                kh.getEmail(),
                kh.getDiaChi(),
                ngayDangKy != null ? ngayDangKy.format(NGAY_DANG_KY_FORMAT) : "",
                hienThiTrangThai(kh.getTrangThai()),
                kh.getGhiChu()
        };
    }

    private KhachHang layDuLieuTuForm() {
        KhachHang kh = new KhachHang();
        kh.setMaKhachHang(view.getTxtMaKhachHang().getText().trim());
        kh.setHoTen(view.getTxtHoTen().getText().trim());
        kh.setSoDienThoai(view.getTxtSoDienThoai().getText().trim());
        kh.setEmail(view.getTxtEmail().getText().trim());
        kh.setDiaChi(view.getTxtDiaChi().getText().trim());
        kh.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));
        kh.setGhiChu(view.getTxtGhiChu().getText().trim());

        return kh;
    }

    private void lamMoiForm() {
        view.getTxtMaKhachHang().setText("");
        view.getTxtHoTen().setText("");
        view.getTxtSoDienThoai().setText("");
        view.getTxtEmail().setText("");
        view.getTxtDiaChi().setText("");
        view.getTxtGhiChu().setText("");
        view.getTxtTimKiem().setText("");

        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaKhachHang().setText(model.getValueAt(row, 1).toString());
        view.getTxtHoTen().setText(model.getValueAt(row, 2).toString());
        view.getTxtSoDienThoai().setText(nullToEmpty(model.getValueAt(row, 3)));
        view.getTxtEmail().setText(nullToEmpty(model.getValueAt(row, 4)));
        view.getTxtDiaChi().setText(nullToEmpty(model.getValueAt(row, 5)));
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 7).toString());
        view.getTxtGhiChu().setText(nullToEmpty(model.getValueAt(row, 8)));
    }

    private String nullToEmpty(Object value) {
        return value == null ? "" : value.toString();
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        return switch (trangThaiUI) {
            case "Hoạt động" -> "HoatDong";
            case "Ngừng hoạt động" -> "NgungHoatDong";
            default -> "HoatDong";
        };
    }

    private String hienThiTrangThai(String trangThaiDB) {
        return switch (trangThaiDB) {
            case "HoatDong" -> "Hoạt động";
            case "NgungHoatDong" -> "Ngừng hoạt động";
            default -> "Hoạt động";
        };
    }
}
