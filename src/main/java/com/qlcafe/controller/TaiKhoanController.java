package com.qlcafe.controller;

import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.TaiKhoanDAO;
import com.qlcafe.dao.VaiTroDAO;
import com.qlcafe.model.NhanVien;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.TaiKhoan;
import com.qlcafe.model.VaiTro;
import com.qlcafe.util.Session;
import com.qlcafe.view.account.TaiKhoanPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TaiKhoanController {

    private static final DateTimeFormatter DINH_DANG_NGAY =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final TaiKhoanPanel view;
    private final TaiKhoanDAO dao;
    private final NhanVienDAO nhanVienDAO;
    private final VaiTroDAO vaiTroDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public TaiKhoanController(TaiKhoanPanel view) {
        this.view = view;
        this.dao = new TaiKhoanDAO();
        this.nhanVienDAO = new NhanVienDAO();
        this.vaiTroDAO = new VaiTroDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadNhanVien();
        loadVaiTro();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("TAI_KHOAN_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("TAI_KHOAN_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("TAI_KHOAN_XOA"));
        view.getBtnDoiMatKhau().setEnabled(Session.hasPermission("TAI_KHOAN_DOI_MAT_KHAU"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("tai_khoan");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themTaiKhoan());
        view.getBtnSua().addActionListener(e -> suaTaiKhoan());
        view.getBtnDoiMatKhau().addActionListener(e -> doiMatKhau());
        view.getBtnXoa().addActionListener(e -> xoaTaiKhoan());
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

    private void loadNhanVien() {
        view.getCboNhanVien().removeAllItems();
        List<NhanVien> danhSach = nhanVienDAO.getAll();
        for (NhanVien nv : danhSach) {
            view.getCboNhanVien().addItem(nv.getNhanVienId() + " - " + nv.getHoTen());
        }
    }

    private void loadVaiTro() {
        view.getCboVaiTro().removeAllItems();
        List<VaiTro> danhSach = vaiTroDAO.getAll();
        for (VaiTro vt : danhSach) {
            view.getCboVaiTro().addItem(vt.getVaiTroId() + " - " + vt.getTenVaiTro());
        }
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<TaiKhoan> danhSach = dao.getAll();

        for (TaiKhoan tk : danhSach) {
            model.addRow(new Object[]{
                    tk.getTaiKhoanId(),
                    tk.getTenDangNhap(),
                    tk.getHoTenNhanVien(),
                    tk.getTenVaiTro(),
                    hienThiTrangThai(tk.getTrangThai()),
                    tk.getLanDangNhapCuoi() == null ? "" : tk.getLanDangNhapCuoi().format(DINH_DANG_NGAY)
            });
        }
    }

    private void themTaiKhoan() {
        String tenDangNhap = view.getTxtTenDangNhap().getText().trim();
        String matKhau = new String(view.getTxtMatKhau().getPassword()).trim();

        if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên đăng nhập và mật khẩu!");
            return;
        }

        if (dao.existsTenDangNhap(tenDangNhap)) {
            JOptionPane.showMessageDialog(view, "Tên đăng nhập đã tồn tại!");
            return;
        }

        int nhanVienId = layIdDangChon(view.getCboNhanVien());
        int vaiTroId = layIdDangChon(view.getCboVaiTro());

        if (nhanVienId == -1 || vaiTroId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên và vai trò hợp lệ!");
            return;
        }

        if (dao.existsNhanVienId(nhanVienId)) {
            JOptionPane.showMessageDialog(view, "Nhân viên này đã có tài khoản!");
            return;
        }

        TaiKhoan tk = new TaiKhoan();
        tk.setTenDangNhap(tenDangNhap);
        tk.setNhanVienId(nhanVienId);
        tk.setVaiTroId(vaiTroId);
        tk.setTrangThai(chuyenTrangThaiSangDB(view.getCboTrangThai().getSelectedItem().toString()));

        boolean result = dao.insert(tk, matKhau);

        if (result) {
            ghiNhatKy("Tạo tài khoản", 0, "Tạo tài khoản " + tenDangNhap);
            JOptionPane.showMessageDialog(view, "Tạo tài khoản thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Tạo tài khoản thất bại!");
        }
    }

    private void suaTaiKhoan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản cần sửa!");
            return;
        }

        String tenDangNhap = view.getTxtTenDangNhap().getText().trim();
        if (tenDangNhap.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên đăng nhập!");
            return;
        }

        int taiKhoanId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsTenDangNhapKhacId(tenDangNhap, taiKhoanId)) {
            JOptionPane.showMessageDialog(view, "Tên đăng nhập đã tồn tại!");
            return;
        }

        int nhanVienId = layIdDangChon(view.getCboNhanVien());
        int vaiTroId = layIdDangChon(view.getCboVaiTro());

        if (nhanVienId == -1 || vaiTroId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên và vai trò hợp lệ!");
            return;
        }

        if (dao.existsNhanVienIdKhacId(nhanVienId, taiKhoanId)) {
            JOptionPane.showMessageDialog(view, "Nhân viên này đã có tài khoản khác!");
            return;
        }

        TaiKhoan tk = new TaiKhoan();
        tk.setTaiKhoanId(taiKhoanId);
        tk.setTenDangNhap(tenDangNhap);
        tk.setNhanVienId(nhanVienId);
        tk.setVaiTroId(vaiTroId);
        tk.setTrangThai(chuyenTrangThaiSangDB(view.getCboTrangThai().getSelectedItem().toString()));

        boolean result = dao.update(tk);

        if (result) {
            ghiNhatKy("Cập nhật tài khoản", taiKhoanId, "Cập nhật tài khoản " + tenDangNhap);
            JOptionPane.showMessageDialog(view, "Cập nhật tài khoản thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật tài khoản thất bại!");
        }
    }

    private void doiMatKhau() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản cần đổi mật khẩu!");
            return;
        }

        String matKhauMoi = new String(view.getTxtMatKhau().getPassword()).trim();
        if (matKhauMoi.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mật khẩu mới vào ô Mật khẩu!");
            return;
        }

        int taiKhoanId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận đổi mật khẩu cho tài khoản này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.doiMatKhau(taiKhoanId, matKhauMoi);

        if (result) {
            ghiNhatKy("Đổi mật khẩu", taiKhoanId, "Đổi mật khẩu tài khoản ID " + taiKhoanId);
            JOptionPane.showMessageDialog(view, "Đổi mật khẩu thành công!");
            view.getTxtMatKhau().setText("");
        } else {
            JOptionPane.showMessageDialog(view, "Đổi mật khẩu thất bại!");
        }
    }

    private void xoaTaiKhoan() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản cần xóa!");
            return;
        }

        int taiKhoanId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (taiKhoanId == Session.getTaiKhoanId()) {
            JOptionPane.showMessageDialog(view, "Không thể xóa tài khoản đang đăng nhập!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa tài khoản này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.delete(taiKhoanId);

        if (result) {
            ghiNhatKy("Xóa tài khoản", taiKhoanId, "Xóa tài khoản ID " + taiKhoanId);
            JOptionPane.showMessageDialog(view, "Xóa tài khoản thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại! Có thể tài khoản đang liên kết với hóa đơn/nhật ký.");
        }
    }

    private void lamMoi() {
        view.getTxtTenDangNhap().setText("");
        view.getTxtMatKhau().setText("");

        if (view.getCboNhanVien().getItemCount() > 0) {
            view.getCboNhanVien().setSelectedIndex(0);
        }
        if (view.getCboVaiTro().getItemCount() > 0) {
            view.getCboVaiTro().setSelectedIndex(0);
        }
        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();

        view.getTxtTenDangNhap().setText(model.getValueAt(row, 1).toString());
        view.getTxtMatKhau().setText("");
        chonTheoTen(view.getCboNhanVien(), model.getValueAt(row, 2).toString());
        chonTheoTen(view.getCboVaiTro(), model.getValueAt(row, 3).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 4).toString());
    }

    private void chonTheoTen(JComboBox<String> combo, String ten) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item.endsWith(" - " + ten)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private int layIdDangChon(JComboBox<String> combo) {
        Object selected = combo.getSelectedItem();
        if (selected == null) return -1;

        try {
            return Integer.parseInt(selected.toString().split(" - ")[0]);
        } catch (Exception e) {
            return -1;
        }
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        return "Khóa".equals(trangThaiUI) ? "Khoa" : "HoatDong";
    }

    private String hienThiTrangThai(String trangThaiDB) {
        return "Khoa".equals(trangThaiDB) ? "Khóa" : "Hoạt động";
    }
}
