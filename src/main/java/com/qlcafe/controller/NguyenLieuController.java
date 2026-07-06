package com.qlcafe.controller;

import com.qlcafe.dao.NguyenLieuDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.NguyenLieu;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.inventory.NguyenLieuPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class NguyenLieuController {

    private final NguyenLieuPanel view;
    private final NguyenLieuDAO nguyenLieuDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public NguyenLieuController(NguyenLieuPanel view) {
        this.view = view;
        this.nguyenLieuDAO = new NguyenLieuDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("KHO_NGUYEN_LIEU_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("KHO_NGUYEN_LIEU_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("KHO_NGUYEN_LIEU_XOA"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("nguyen_lieu");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themNguyenLieu());
        view.getBtnSua().addActionListener(e -> suaNguyenLieu());
        view.getBtnXoa().addActionListener(e -> xoaNguyenLieu());
        view.getBtnLamMoi().addActionListener(e -> {
            lamMoiForm();
            loadData();
        });
        view.getBtnReset().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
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

        List<NguyenLieu> danhSach = nguyenLieuDAO.getAll();

        for (NguyenLieu nl : danhSach) {
            model.addRow(taoDong(nl));
        }
    }

    private Object[] taoDong(NguyenLieu nl) {
        return new Object[]{
                nl.getNguyenLieuId(),
                nl.getMaNguyenLieu(),
                nl.getTenNguyenLieu(),
                nl.getDonViTinh(),
                nl.getSoLuongTon(),
                nl.getMucCanhBao(),
                nl.getGiaNhapGanNhat(),
                hienThiTrangThai(nl.getTrangThai())
        };
    }

    private void themNguyenLieu() {
        String maNguyenLieu = view.getTxtMaNguyenLieu().getText().trim();
        String tenNguyenLieu = view.getTxtTenNguyenLieu().getText().trim();
        String donViTinh = view.getTxtDonViTinh().getText().trim();
        String soLuongTonText = view.getTxtSoLuongTon().getText().trim();
        String mucCanhBaoText = view.getTxtMucCanhBao().getText().trim();
        String giaNhapText = view.getTxtGiaNhapGanNhat().getText().trim();

        if (maNguyenLieu.isEmpty() || tenNguyenLieu.isEmpty() || donViTinh.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã, tên và đơn vị tính nguyên liệu!");
            return;
        }

        if (nguyenLieuDAO.existsMaNguyenLieu(maNguyenLieu)) {
            JOptionPane.showMessageDialog(view, "Mã nguyên liệu đã tồn tại!");
            return;
        }

        double[] soLieu = doiVaKiemTraSoLieu(soLuongTonText, mucCanhBaoText, giaNhapText);
        if (soLieu == null) {
            return;
        }

        NguyenLieu nl = new NguyenLieu();
        nl.setMaNguyenLieu(maNguyenLieu);
        nl.setTenNguyenLieu(tenNguyenLieu);
        nl.setDonViTinh(donViTinh);
        nl.setSoLuongTon(soLieu[0]);
        nl.setMucCanhBao(soLieu[1]);
        nl.setGiaNhapGanNhat(soLieu[2]);

        boolean result = nguyenLieuDAO.insert(nl);

        if (result) {
            ghiNhatKy("Thêm nguyên liệu", 0, "Thêm nguyên liệu " + maNguyenLieu + " - " + tenNguyenLieu);
            JOptionPane.showMessageDialog(view, "Thêm nguyên liệu thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm nguyên liệu thất bại!");
        }
    }

    private void suaNguyenLieu() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nguyên liệu cần sửa!");
            return;
        }

        String maNguyenLieu = view.getTxtMaNguyenLieu().getText().trim();
        String tenNguyenLieu = view.getTxtTenNguyenLieu().getText().trim();
        String donViTinh = view.getTxtDonViTinh().getText().trim();
        String soLuongTonText = view.getTxtSoLuongTon().getText().trim();
        String mucCanhBaoText = view.getTxtMucCanhBao().getText().trim();
        String giaNhapText = view.getTxtGiaNhapGanNhat().getText().trim();

        if (maNguyenLieu.isEmpty() || tenNguyenLieu.isEmpty() || donViTinh.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã, tên và đơn vị tính nguyên liệu!");
            return;
        }

        int nguyenLieuId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (nguyenLieuDAO.existsMaNguyenLieuKhacId(maNguyenLieu, nguyenLieuId)) {
            JOptionPane.showMessageDialog(view, "Mã nguyên liệu đã tồn tại!");
            return;
        }

        double[] soLieu = doiVaKiemTraSoLieu(soLuongTonText, mucCanhBaoText, giaNhapText);
        if (soLieu == null) {
            return;
        }

        NguyenLieu nl = new NguyenLieu();
        nl.setNguyenLieuId(nguyenLieuId);
        nl.setMaNguyenLieu(maNguyenLieu);
        nl.setTenNguyenLieu(tenNguyenLieu);
        nl.setDonViTinh(donViTinh);
        nl.setSoLuongTon(soLieu[0]);
        nl.setMucCanhBao(soLieu[1]);
        nl.setGiaNhapGanNhat(soLieu[2]);

        boolean result = nguyenLieuDAO.update(nl);

        if (result) {
            ghiNhatKy("Cập nhật nguyên liệu", nguyenLieuId, "Cập nhật nguyên liệu " + maNguyenLieu + " - " + tenNguyenLieu);
            JOptionPane.showMessageDialog(view, "Cập nhật nguyên liệu thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật nguyên liệu thất bại!");
        }
    }

    private void xoaNguyenLieu() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nguyên liệu cần xóa!");
            return;
        }

        int nguyenLieuId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa nguyên liệu này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = nguyenLieuDAO.delete(nguyenLieuId);

            if (result) {
                ghiNhatKy("Xóa nguyên liệu", nguyenLieuId, "Xóa nguyên liệu ID " + nguyenLieuId);
                JOptionPane.showMessageDialog(view, "Xóa nguyên liệu thành công!");
                loadData();
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể nguyên liệu này đang được sử dụng."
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

        List<NguyenLieu> danhSach = nguyenLieuDAO.search(keyword);

        if (danhSach.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Không tìm thấy nguyên liệu!");
            return;
        }

        for (NguyenLieu nl : danhSach) {
            model.addRow(taoDong(nl));
        }
    }

    private void lamMoiForm() {
        view.getTxtMaNguyenLieu().setText("");
        view.getTxtTenNguyenLieu().setText("");
        view.getTxtDonViTinh().setText("");
        view.getTxtSoLuongTon().setText("");
        view.getTxtMucCanhBao().setText("");
        view.getTxtGiaNhapGanNhat().setText("");
        view.getTxtTimKiem().setText("");
        view.getTable().clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaNguyenLieu().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenNguyenLieu().setText(model.getValueAt(row, 2).toString());
        view.getTxtDonViTinh().setText(model.getValueAt(row, 3).toString());
        view.getTxtSoLuongTon().setText(model.getValueAt(row, 4).toString());
        view.getTxtMucCanhBao().setText(model.getValueAt(row, 5).toString());
        view.getTxtGiaNhapGanNhat().setText(model.getValueAt(row, 6).toString());
    }

    /**
     * Đổi 3 chuỗi nhập liệu (tồn kho, mức cảnh báo, giá nhập) sang số và kiểm tra
     * không âm. Trả về null (và tự hiển thị thông báo lỗi) nếu không hợp lệ.
     */
    private double[] doiVaKiemTraSoLieu(String soLuongTonText, String mucCanhBaoText, String giaNhapText) {
        if (soLuongTonText.isEmpty() || mucCanhBaoText.isEmpty() || giaNhapText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ tồn kho, mức cảnh báo và giá nhập!");
            return null;
        }

        double soLuongTon;
        double mucCanhBao;
        double giaNhap;

        try {
            soLuongTon = Double.parseDouble(soLuongTonText);
            if (soLuongTon < 0) {
                JOptionPane.showMessageDialog(view, "Tồn kho không được âm!");
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Tồn kho phải là số!");
            return null;
        }

        try {
            mucCanhBao = Double.parseDouble(mucCanhBaoText);
            if (mucCanhBao < 0) {
                JOptionPane.showMessageDialog(view, "Mức cảnh báo không được âm!");
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Mức cảnh báo phải là số!");
            return null;
        }

        try {
            giaNhap = Double.parseDouble(giaNhapText);
            if (giaNhap < 0) {
                JOptionPane.showMessageDialog(view, "Giá nhập gần nhất không được âm!");
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Giá nhập gần nhất phải là số!");
            return null;
        }

        return new double[]{soLuongTon, mucCanhBao, giaNhap};
    }

    private String hienThiTrangThai(String trangThaiDB) {
        if (trangThaiDB == null) {
            return "";
        }
        return switch (trangThaiDB) {
            case "ConHang" -> "Còn hàng";
            case "SapHet" -> "Sắp hết";
            case "HetHang" -> "Hết hàng";
            default -> trangThaiDB;
        };
    }
}
