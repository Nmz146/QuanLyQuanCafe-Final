package com.qlcafe.controller;

import com.qlcafe.dao.ChiTietPhieuNhapDAO;
import com.qlcafe.dao.NguyenLieuDAO;
import com.qlcafe.dao.NhaCungCapDAO;
import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.PhieuNhapDAO;
import com.qlcafe.model.ChiTietPhieuNhap;
import com.qlcafe.model.NguyenLieu;
import com.qlcafe.model.NhaCungCap;
import com.qlcafe.model.NhanVien;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.PhieuNhap;
import com.qlcafe.util.Session;
import com.qlcafe.view.inventory.PhieuNhapPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Dimension;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class PhieuNhapController {

    private static final DateTimeFormatter DINH_DANG_NGAY =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final NumberFormat DINH_DANG_TIEN = NumberFormat.getInstance(new Locale("vi", "VN"));

    private final PhieuNhapPanel view;
    private final PhieuNhapDAO phieuNhapDAO = new PhieuNhapDAO();
    private final ChiTietPhieuNhapDAO chiTietDAO = new ChiTietPhieuNhapDAO();
    private final NhaCungCapDAO nhaCungCapDAO = new NhaCungCapDAO();
    private final NhanVienDAO nhanVienDAO = new NhanVienDAO();
    private final NguyenLieuDAO nguyenLieuDAO = new NguyenLieuDAO();
    private final NhatKyHoatDongDAO nhatKyDAO = new NhatKyHoatDongDAO();

    private List<PhieuNhap> danhSachLichSuDangHienThi;

    public PhieuNhapController(PhieuNhapPanel view) {
        this.view = view;

        initEvents();
        apDungPhanQuyen();
        loadNhaCungCap();
        loadNhanVien();
        loadNguyenLieu();
        loadLichSu();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThemDong().setEnabled(Session.hasPermission("PHIEU_NHAP_TAO"));
        view.getBtnXoaDong().setEnabled(Session.hasPermission("PHIEU_NHAP_TAO"));
        view.getBtnLuuPhieu().setEnabled(Session.hasPermission("PHIEU_NHAP_TAO"));
        view.getBtnXoaPhieu().setEnabled(Session.hasPermission("PHIEU_NHAP_XOA"));
        view.getBtnXemChiTiet().setEnabled(Session.hasPermission("PHIEU_NHAP_XEM_CHI_TIET"));
    }

    private void initEvents() {
        view.getBtnThemDong().addActionListener(e -> themDongVaoGioHang());
        view.getBtnXoaDong().addActionListener(e -> xoaDongDaChon());
        view.getBtnLuuPhieu().addActionListener(e -> luuPhieuNhap());
        view.getBtnLamMoi().addActionListener(e -> lamMoiForm());

        view.getBtnTim().addActionListener(e -> timKiem());
        view.getBtnXemChiTiet().addActionListener(e -> xemChiTiet());
        view.getBtnXoaPhieu().addActionListener(e -> xoaPhieu());
    }

    private void loadNhaCungCap() {
        view.getCboNhaCungCap().removeAllItems();
        for (NhaCungCap ncc : nhaCungCapDAO.getAll()) {
            view.getCboNhaCungCap().addItem(ncc.getNhaCungCapId() + " - " + ncc.getTenNcc());
        }
    }

    private void loadNhanVien() {
        view.getCboNhanVien().removeAllItems();
        for (NhanVien nv : nhanVienDAO.getAll()) {
            view.getCboNhanVien().addItem(nv.getNhanVienId() + " - " + nv.getHoTen());
        }
    }

    private void loadNguyenLieu() {
        view.getCboNguyenLieu().removeAllItems();
        for (NguyenLieu nl : nguyenLieuDAO.getAll()) {
            view.getCboNguyenLieu().addItem(nl.getNguyenLieuId() + " - " + nl.getTenNguyenLieu() + " (" + nl.getDonViTinh() + ")");
        }
    }

    private void loadLichSu() {
        danhSachLichSuDangHienThi = phieuNhapDAO.getAll();
        hienThiLichSu(danhSachLichSuDangHienThi);
    }

    private void hienThiLichSu(List<PhieuNhap> danhSach) {
        DefaultTableModel model = view.getTableLichSuModel();
        model.setRowCount(0);

        for (PhieuNhap pn : danhSach) {
            model.addRow(new Object[]{
                    pn.getPhieuNhapId(),
                    pn.getMaPhieuNhap(),
                    pn.getTenNcc(),
                    pn.getTenNhanVien(),
                    pn.getNgayNhap() == null ? "" : pn.getNgayNhap().format(DINH_DANG_NGAY),
                    DINH_DANG_TIEN.format(pn.getTongTien())
            });
        }
    }

    private void themDongVaoGioHang() {
        int nguyenLieuId = layIdDangChon(view.getCboNguyenLieu());
        if (nguyenLieuId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nguyên liệu!");
            return;
        }

        String soLuongText = view.getTxtSoLuong().getText().trim();
        String donGiaText = view.getTxtDonGia().getText().trim();

        double soLuong;
        double donGia;

        try {
            soLuong = Double.parseDouble(soLuongText);
            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(view, "Số lượng phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Số lượng phải là số!");
            return;
        }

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

        NguyenLieu nl = nguyenLieuDAO.getById(nguyenLieuId);
        if (nl == null) {
            JOptionPane.showMessageDialog(view, "Nguyên liệu không hợp lệ!");
            return;
        }

        double thanhTien = soLuong * donGia;

        view.getTableCartModel().addRow(new Object[]{
                nl.getTenNguyenLieu(),
                nl.getDonViTinh(),
                soLuong,
                donGia,
                thanhTien,
                nguyenLieuId
        });

        view.getTxtSoLuong().setText("");
        view.getTxtDonGia().setText("");

        capNhatTongTienHienThi();
    }

    private void xoaDongDaChon() {
        int row = view.getTableCart().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn dòng cần xóa!");
            return;
        }

        view.getTableCartModel().removeRow(row);
        capNhatTongTienHienThi();
    }

    private void capNhatTongTienHienThi() {
        double tong = 0;
        DefaultTableModel model = view.getTableCartModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            tong += ((Number) model.getValueAt(i, 4)).doubleValue();
        }
        view.getLblTongTien().setText("Tổng tiền: " + DINH_DANG_TIEN.format(tong) + " đ");
    }

    private void luuPhieuNhap() {
        DefaultTableModel cart = view.getTableCartModel();

        if (cart.getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "Vui lòng thêm ít nhất 1 dòng nguyên liệu!");
            return;
        }

        int nhaCungCapId = layIdDangChon(view.getCboNhaCungCap());
        int nhanVienId = layIdDangChon(view.getCboNhanVien());

        if (nhaCungCapId == -1 || nhanVienId == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhà cung cấp và nhân viên!");
            return;
        }

        double tongTien = 0;
        for (int i = 0; i < cart.getRowCount(); i++) {
            tongTien += ((Number) cart.getValueAt(i, 4)).doubleValue();
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận lưu phiếu nhập với tổng tiền " + DINH_DANG_TIEN.format(tongTien) + " đ?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        PhieuNhap pn = new PhieuNhap();
        pn.setMaPhieuNhap("PN" + System.currentTimeMillis());
        pn.setNhaCungCapId(nhaCungCapId);
        pn.setNhanVienId(nhanVienId);
        pn.setTongTien(tongTien);

        int phieuNhapId = phieuNhapDAO.insertAndReturnId(pn);

        if (phieuNhapId == -1) {
            JOptionPane.showMessageDialog(view, "Lưu phiếu nhập thất bại!");
            return;
        }

        for (int i = 0; i < cart.getRowCount(); i++) {
            ChiTietPhieuNhap ct = new ChiTietPhieuNhap();
            ct.setPhieuNhapId(phieuNhapId);
            ct.setNguyenLieuId(((Number) cart.getValueAt(i, 5)).intValue());
            double soLuong = ((Number) cart.getValueAt(i, 2)).doubleValue();
            double donGia = ((Number) cart.getValueAt(i, 3)).doubleValue();
            ct.setSoLuong(soLuong);
            ct.setDonGia(donGia);
            ct.setThanhTien(((Number) cart.getValueAt(i, 4)).doubleValue());

            chiTietDAO.insert(ct);
            nguyenLieuDAO.congThemSoLuongTon(ct.getNguyenLieuId(), soLuong, donGia);
        }

        ghiNhatKy("Tạo phiếu nhập", "phieu_nhap", phieuNhapId,
                "Tạo phiếu nhập " + pn.getMaPhieuNhap() + " tổng tiền " + DINH_DANG_TIEN.format(tongTien) + " đ");

        JOptionPane.showMessageDialog(view, "Lưu phiếu nhập thành công! Tồn kho nguyên liệu đã được cập nhật.");

        lamMoiForm();
        loadNguyenLieu();
        loadLichSu();
    }

    private void lamMoiForm() {
        view.getTableCartModel().setRowCount(0);
        view.getTxtSoLuong().setText("");
        view.getTxtDonGia().setText("");
        capNhatTongTienHienThi();
    }

    private void timKiem() {
        String keyword = view.getTxtTimKiem().getText().trim();
        if (keyword.isEmpty()) {
            loadLichSu();
            return;
        }

        danhSachLichSuDangHienThi = phieuNhapDAO.search(keyword);
        hienThiLichSu(danhSachLichSuDangHienThi);
    }

    private void xemChiTiet() {
        int row = view.getTableLichSu().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn phiếu nhập cần xem!");
            return;
        }

        int phieuNhapId = Integer.parseInt(view.getTableLichSuModel().getValueAt(row, 0).toString());
        List<ChiTietPhieuNhap> chiTiet = chiTietDAO.getByPhieuNhapId(phieuNhapId);

        String[] cols = {"Nguyên liệu", "ĐVT", "Số lượng", "Đơn giá", "Thành tiền"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (ChiTietPhieuNhap ct : chiTiet) {
            model.addRow(new Object[]{
                    ct.getTenNguyenLieu(),
                    ct.getDonViTinh(),
                    ct.getSoLuong(),
                    DINH_DANG_TIEN.format(ct.getDonGia()),
                    DINH_DANG_TIEN.format(ct.getThanhTien())
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(600, 250));

        JOptionPane.showMessageDialog(view, scrollPane, "Chi tiết phiếu nhập", JOptionPane.PLAIN_MESSAGE);
    }

    private void xoaPhieu() {
        int row = view.getTableLichSu().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn phiếu nhập cần xóa!");
            return;
        }

        int phieuNhapId = Integer.parseInt(view.getTableLichSuModel().getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xóa phiếu nhập sẽ hoàn tác lại tồn kho nguyên liệu tương ứng. Bạn có chắc chắn?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        List<ChiTietPhieuNhap> chiTiet = chiTietDAO.getByPhieuNhapId(phieuNhapId);

        boolean result = phieuNhapDAO.delete(phieuNhapId);

        if (result) {
            for (ChiTietPhieuNhap ct : chiTiet) {
                nguyenLieuDAO.dieuChinhSoLuongTon(ct.getNguyenLieuId(), -ct.getSoLuong());
            }

            ghiNhatKy("Xóa phiếu nhập", "phieu_nhap", phieuNhapId, "Xóa phiếu nhập và hoàn tác tồn kho liên quan");

            JOptionPane.showMessageDialog(view, "Xóa phiếu nhập thành công, đã hoàn tác tồn kho!");
            loadNguyenLieu();
            loadLichSu();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại!");
        }
    }

    private void ghiNhatKy(String hanhDong, String doiTuong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong(doiTuong);
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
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
}
