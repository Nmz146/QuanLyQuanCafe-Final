package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.DoUongDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.DoUong;
import com.qlcafe.model.HoaDon;
import com.qlcafe.view.pos.POSPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class POSController {

    private final POSPanel view;

    private final BanCafeDAO banCafeDAO;
    private final DoUongDAO doUongDAO;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;

    private final Map<String, BanCafe> mapBan = new HashMap<>();
    private final Map<String, DoUong> mapDoUong = new HashMap<>();

    private final List<CartItem> gioHang = new ArrayList<>();

    private double tongTien = 0;

    // Tạm thời dùng tài khoản ID = 1
    // Sau này nếu muốn chuẩn hơn, truyền taiKhoanId từ DangNhapController sang MainFrame
    private final int taiKhoanIdDangNhap = 1;

    public POSController(POSPanel view) {
        this.view = view;

        this.banCafeDAO = new BanCafeDAO();
        this.doUongDAO = new DoUongDAO();
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();

        initEvents();
        loadBan();
        loadDoUong();
        lamMoiHoaDon();
    }

    private void initEvents() {
        view.getBtnThemMon().addActionListener(e -> themMon());
        view.getBtnXoaMon().addActionListener(e -> xoaMon());
        view.getBtnLamMoi().addActionListener(e -> lamMoiHoaDon());
        view.getBtnThanhToan().addActionListener(e -> thanhToan());
        view.getCboBan().addActionListener(e -> capNhatBanDangChon());
    }

    private void loadBan() {
        view.getCboBan().removeAllItems();
        mapBan.clear();

        List<BanCafe> danhSachBan = banCafeDAO.getAll();

        for (BanCafe ban : danhSachBan) {
            String item = ban.getBanId() + " - " + ban.getTenBan();
            view.getCboBan().addItem(item);
            mapBan.put(item, ban);
        }

        view.getCboBan().addItem("0 - Mang đi");
    }

    private void loadDoUong() {
        view.getCboDoUong().removeAllItems();
        mapDoUong.clear();

        List<DoUong> danhSachDoUong = doUongDAO.getAll();

        for (DoUong du : danhSachDoUong) {
            if ("ConBan".equals(du.getTrangThai())) {
                String item = du.getDoUongId()
                        + " - "
                        + du.getTenMon()
                        + " - "
                        + du.getDonGia();

                view.getCboDoUong().addItem(item);
                mapDoUong.put(item, du);
            }
        }
    }

    private void capNhatBanDangChon() {
        Object selected = view.getCboBan().getSelectedItem();

        if (selected == null) {
            view.getLblBanDangChon().setText("Hóa đơn: ");
            return;
        }

        view.getLblBanDangChon().setText("Hóa đơn: " + selected.toString());
    }

    private void themMon() {
        Object selected = view.getCboDoUong().getSelectedItem();

        if (selected == null) {
            JOptionPane.showMessageDialog(view, "Không có đồ uống để chọn!");
            return;
        }

        String soLuongText = view.getTxtSoLuong().getText().trim();

        if (soLuongText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập số lượng!");
            return;
        }

        int soLuong;

        try {
            soLuong = Integer.parseInt(soLuongText);

            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(view, "Số lượng phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Số lượng phải là số!");
            return;
        }

        DoUong du = mapDoUong.get(selected.toString());

        if (du == null) {
            JOptionPane.showMessageDialog(view, "Không tìm thấy đồ uống!");
            return;
        }

        double thanhTien = soLuong * du.getDonGia();

        CartItem item = new CartItem(
                du.getDoUongId(),
                du.getTenMon(),
                soLuong,
                du.getDonGia(),
                thanhTien
        );

        gioHang.add(item);

        loadGioHangLenTable();

        view.getTxtSoLuong().setText("");
    }

    private void xoaMon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần xóa!");
            return;
        }

        gioHang.remove(row);

        loadGioHangLenTable();
    }

    private void loadGioHangLenTable() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        tongTien = 0;

        int stt = 1;

        for (CartItem item : gioHang) {
            tongTien += item.getThanhTien();

            model.addRow(new Object[]{
                    stt++,
                    item.getTenMon(),
                    item.getSoLuong(),
                    item.getDonGia(),
                    item.getThanhTien()
            });
        }

        view.getLblTongTien().setText("Tổng tiền: " + tongTien + " VNĐ");
    }

    private void lamMoiHoaDon() {
        gioHang.clear();

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        tongTien = 0;

        view.getTxtSoLuong().setText("");
        view.getLblTongTien().setText("Tổng tiền: 0 VNĐ");

        capNhatBanDangChon();
    }

    private void thanhToan() {
        if (gioHang.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Hóa đơn chưa có món!");
            return;
        }

        Object selectedBan = view.getCboBan().getSelectedItem();

        if (selectedBan == null) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn!");
            return;
        }

        String banKey = selectedBan.toString();
        BanCafe ban = mapBan.get(banKey);

        Integer banId = null;
        String loaiHoaDon = "TaiQuan";

        if (ban == null) {
            loaiHoaDon = "MangDi";
        } else {
            banId = ban.getBanId();
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận thanh toán?\nTổng tiền: " + tongTien + " VNĐ",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String maHoaDon = taoMaHoaDon();

        HoaDon hoaDon = new HoaDon();
        hoaDon.setMaHoaDon(maHoaDon);
        hoaDon.setBanId(banId);
        hoaDon.setTaiKhoanId(taiKhoanIdDangNhap);
        hoaDon.setLoaiHoaDon(loaiHoaDon);
        hoaDon.setTrangThai("DangPhucVu");
        hoaDon.setTongTien(tongTien);

        int hoaDonId = hoaDonDAO.insertAndReturnId(hoaDon);

        if (hoaDonId == -1) {
            JOptionPane.showMessageDialog(view, "Tạo hóa đơn thất bại!");
            return;
        }

        boolean insertChiTietOK = true;

        for (CartItem item : gioHang) {
            ChiTietHoaDon ct = new ChiTietHoaDon();
            ct.setHoaDonId(hoaDonId);
            ct.setDoUongId(item.getDoUongId());
            ct.setSoLuong(item.getSoLuong());
            ct.setDonGia(item.getDonGia());
            ct.setThanhTien(item.getThanhTien());

            if (!chiTietHoaDonDAO.insert(ct)) {
                insertChiTietOK = false;
            }
        }

        if (!insertChiTietOK) {
            JOptionPane.showMessageDialog(
                    view,
                    "Có lỗi khi lưu chi tiết hóa đơn!"
            );
            return;
        }

        hoaDonDAO.updateTongTien(hoaDonId, tongTien);

        boolean thanhToanOK = hoaDonDAO.thanhToan(hoaDonId, tongTien);

        if (thanhToanOK) {
            if (banId != null) {
                banCafeDAO.updateTrangThai(banId, "Trong");
            }

            JOptionPane.showMessageDialog(
                    view,
                    "Thanh toán thành công!\nMã hóa đơn: " + maHoaDon
            );

            lamMoiHoaDon();
            loadBan();
            loadDoUong();
        } else {
            JOptionPane.showMessageDialog(view, "Thanh toán thất bại!");
        }
    }

    private String taoMaHoaDon() {
        return "HD" + System.currentTimeMillis();
    }

    private static class CartItem {
        private final int doUongId;
        private final String tenMon;
        private final int soLuong;
        private final double donGia;
        private final double thanhTien;

        public CartItem(int doUongId, String tenMon, int soLuong,
                        double donGia, double thanhTien) {
            this.doUongId = doUongId;
            this.tenMon = tenMon;
            this.soLuong = soLuong;
            this.donGia = donGia;
            this.thanhTien = thanhTien;
        }

        public int getDoUongId() {
            return doUongId;
        }

        public String getTenMon() {
            return tenMon;
        }

        public int getSoLuong() {
            return soLuong;
        }

        public double getDonGia() {
            return donGia;
        }

        public double getThanhTien() {
            return thanhTien;
        }
    }
}