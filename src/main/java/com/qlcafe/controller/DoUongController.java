package com.qlcafe.controller;

import com.qlcafe.dao.DoUongDAO;
import com.qlcafe.dao.LoaiDoUongDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.DoUong;
import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.DoUongDataBus;
import com.qlcafe.util.HinhAnhDoUongHelper;
import com.qlcafe.util.Session;
import com.qlcafe.view.menu.DoUongPanel;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoUongController {

    private final DoUongPanel view;
    private final DoUongDAO doUongDAO;
    private final LoaiDoUongDAO loaiDoUongDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    private final Map<Integer, String> mapLoaiIdTen = new HashMap<>();
    private List<DoUong> danhSachHienThi = new ArrayList<>();

    public DoUongController(DoUongPanel view) {
        this.view = view;
        this.doUongDAO = new DoUongDAO();
        this.loaiDoUongDAO = new LoaiDoUongDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        apDungPhanQuyen();
        loadLoaiDoUong();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("DO_UONG_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("DO_UONG_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("DO_UONG_XOA"));
        view.getBtnTim().setEnabled(Session.hasPermission("DO_UONG_TIM_KIEM"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("do_uong");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themDoUong());
        view.getBtnSua().addActionListener(e -> suaDoUong());
        view.getBtnXoa().addActionListener(e -> xoaDoUong());
        view.getBtnLamMoi().addActionListener(e -> {
            lamMoiForm();
            loadData();
        });
        view.getBtnReset().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
            loadData();
        });
        view.getBtnTim().addActionListener(e -> timKiem());
        view.getBtnChonAnh().addActionListener(e -> chonAnh());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadLoaiDoUong() {
        view.getCboLoaiDoUong().removeAllItems();
        mapLoaiIdTen.clear();

        List<LoaiDoUong> danhSachLoai = loaiDoUongDAO.getAll();

        for (LoaiDoUong loai : danhSachLoai) {
            mapLoaiIdTen.put(loai.getLoaiId(), loai.getTenLoai());

            // Dạng hiển thị: "1 - Cà phê"
            view.getCboLoaiDoUong().addItem(
                    loai.getLoaiId() + " - " + loai.getTenLoai()
            );
        }
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        danhSachHienThi = doUongDAO.getAll();

        for (DoUong du : danhSachHienThi) {
            String tenLoai = mapLoaiIdTen.getOrDefault(
                    du.getLoaiId(),
                    String.valueOf(du.getLoaiId())
            );

            model.addRow(new Object[]{
                    du.getDoUongId(),
                    du.getMaMon(),
                    du.getTenMon(),
                    tenLoai,
                    du.getDonGia(),
                    du.getDonViTinh(),
                    hienThiTrangThai(du.getTrangThai())
            });
        }
    }

    private void themDoUong() {
        String maMon = view.getTxtMaMon().getText().trim();
        String tenMon = view.getTxtTenMon().getText().trim();
        String donGiaText = view.getTxtDonGia().getText().trim();
        String donViTinh = view.getTxtDonViTinh().getText().trim();

        if (maMon.isEmpty() || tenMon.isEmpty() || donGiaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã món, tên món và đơn giá!");
            return;
        }
        if (doUongDAO.existsMaMon(maMon)) {
            JOptionPane.showMessageDialog(view, "Mã món đã tồn tại!");
            return;
        }

        double donGia;
        try {
            donGia = Double.parseDouble(donGiaText);
            if (donGia <= 0) {
                JOptionPane.showMessageDialog(view, "Đơn giá phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Đơn giá phải là số!");
            return;
        }

        int loaiId = layLoaiIdDangChon();
        if (loaiId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại đồ uống hợp lệ!");
            return;
        }

        DoUong du = new DoUong();
        du.setMaMon(maMon);
        du.setTenMon(tenMon);
        du.setLoaiId(loaiId);
        du.setDonGia(donGia);
        du.setDonViTinh(donViTinh.isEmpty() ? "Ly" : donViTinh);
        du.setMoTa("");
        du.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));
        du.setHinhAnh(view.getTenFileAnhHienTai());

        boolean result = doUongDAO.insert(du);

        if (result) {
            ghiNhatKy("Thêm đồ uống", 0, "Thêm đồ uống " + du.getMaMon() + " - " + du.getTenMon());
            JOptionPane.showMessageDialog(view, "Thêm đồ uống thành công!");
            loadData();
            lamMoiForm();
            DoUongDataBus.thongBaoThayDoi();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm đồ uống thất bại!");
        }
    }

    private void suaDoUong() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần sửa!");
            return;
        }

        String maMon = view.getTxtMaMon().getText().trim();
        String tenMon = view.getTxtTenMon().getText().trim();
        String donGiaText = view.getTxtDonGia().getText().trim();
        String donViTinh = view.getTxtDonViTinh().getText().trim();

        if (maMon.isEmpty() || tenMon.isEmpty() || donGiaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã món, tên món và đơn giá!");
            return;
        }

        double donGia;
        try {
            donGia = Double.parseDouble(donGiaText);
            if (donGia <= 0) {
                JOptionPane.showMessageDialog(view, "Đơn giá phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Đơn giá phải là số!");
            return;
        }

        int doUongId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (doUongDAO.existsMaMonKhacId(maMon, doUongId)) {
            JOptionPane.showMessageDialog(view, "Mã món đã tồn tại!");
            return;
        }

        int loaiId = layLoaiIdDangChon();
        if (loaiId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn loại đồ uống hợp lệ!");
            return;
        }

        DoUong du = new DoUong();
        du.setDoUongId(doUongId);
        du.setMaMon(maMon);
        du.setTenMon(tenMon);
        du.setLoaiId(loaiId);
        du.setDonGia(donGia);
        du.setDonViTinh(donViTinh.isEmpty() ? "Ly" : donViTinh);
        du.setMoTa("");
        du.setTrangThai(chuyenTrangThaiSangDB(
                view.getCboTrangThai().getSelectedItem().toString()
        ));
        du.setHinhAnh(view.getTenFileAnhHienTai());

        boolean result = doUongDAO.update(du);

        if (result) {
            ghiNhatKy("Cập nhật đồ uống", doUongId, "Cập nhật đồ uống " + du.getMaMon() + " - " + du.getTenMon());
            JOptionPane.showMessageDialog(view, "Cập nhật đồ uống thành công!");
            loadData();
            lamMoiForm();
            DoUongDataBus.thongBaoThayDoi();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật đồ uống thất bại!");
        }
    }

    private void xoaDoUong() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần xóa!");
            return;
        }

        int doUongId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa món này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = doUongDAO.delete(doUongId);

            if (result) {
                ghiNhatKy("Xóa đồ uống", doUongId, "Xóa đồ uống ID " + doUongId);
                JOptionPane.showMessageDialog(view, "Xóa đồ uống thành công!");
                loadData();
                lamMoiForm();
                DoUongDataBus.thongBaoThayDoi();
            } else {
                JOptionPane.showMessageDialog(
                        view,
                        "Xóa thất bại! Có thể món này đang nằm trong hóa đơn."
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
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên món cần tìm!");
            return;
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        danhSachHienThi = doUongDAO.searchByName(keyword);

        if (danhSachHienThi.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Không tìm thấy món!");
            return;
        }

        for (DoUong du : danhSachHienThi) {
            String tenLoai = mapLoaiIdTen.getOrDefault(
                    du.getLoaiId(),
                    String.valueOf(du.getLoaiId())
            );

            model.addRow(new Object[]{
                    du.getDoUongId(),
                    du.getMaMon(),
                    du.getTenMon(),
                    tenLoai,
                    du.getDonGia(),
                    du.getDonViTinh(),
                    hienThiTrangThai(du.getTrangThai())
            });
        }
    }

    private void lamMoiForm() {
        view.getTxtMaMon().setText("");
        view.getTxtTenMon().setText("");
        view.getTxtDonGia().setText("");
        view.getTxtDonViTinh().setText("");
        view.getTxtTimKiem().setText("");

        if (view.getCboLoaiDoUong().getItemCount() > 0) {
            view.getCboLoaiDoUong().setSelectedIndex(0);
        }

        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();
        view.setAnhDaChon(HinhAnhDoUongHelper.ANH_MAC_DINH);
    }

    /** Mở hộp thoại chọn ảnh (png/jpg/jpeg), copy vào resources/images/drinks rồi cập nhật preview. */
    private void chonAnh() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Chọn ảnh đồ uống");
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Hình ảnh (*.png, *.jpg, *.jpeg)", "png", "jpg", "jpeg"));

        int ketQua = chooser.showOpenDialog(view);
        if (ketQua != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            String tenFile = HinhAnhDoUongHelper.copyVaoThuMuc(chooser.getSelectedFile());
            view.setAnhDaChon(tenFile);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Không thể sao chép ảnh: " + ex.getMessage());
        }
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            return;
        }

        DefaultTableModel model = view.getTableModel();

        view.getTxtMaMon().setText(model.getValueAt(row, 1).toString());
        view.getTxtTenMon().setText(model.getValueAt(row, 2).toString());
        view.getTxtDonGia().setText(model.getValueAt(row, 4).toString());
        view.getTxtDonViTinh().setText(model.getValueAt(row, 5).toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 6).toString());

        int doUongId = Integer.parseInt(model.getValueAt(row, 0).toString());
        String hinhAnh = danhSachHienThi.stream()
                .filter(du -> du.getDoUongId() == doUongId)
                .map(DoUong::getHinhAnh)
                .findFirst()
                .orElse(HinhAnhDoUongHelper.ANH_MAC_DINH);
        view.setAnhDaChon(hinhAnh);

        String tenLoai = model.getValueAt(row, 3).toString();
        chonLoaiTheoTen(tenLoai);
    }

    private int layLoaiIdDangChon() {
        Object selected = view.getCboLoaiDoUong().getSelectedItem();

        if (selected == null) {
            return -1;
        }

        try {
            String value = selected.toString();

            // Dạng "1 - Cà phê"
            String idText = value.split(" - ")[0];

            return Integer.parseInt(idText);
        } catch (Exception e) {
            return -1;
        }
    }

    private void chonLoaiTheoTen(String tenLoai) {
        JComboBox<String> combo = view.getCboLoaiDoUong();

        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);

            if (item.endsWith(" - " + tenLoai)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        if (trangThaiUI.equals("Đang bán")) {
            return "ConBan";
        }

        return "NgungBan";
    }

    private String hienThiTrangThai(String trangThaiDB) {
        if (trangThaiDB.equals("ConBan")) {
            return "Đang bán";
        }

        return "Ngừng bán";
    }
    
}