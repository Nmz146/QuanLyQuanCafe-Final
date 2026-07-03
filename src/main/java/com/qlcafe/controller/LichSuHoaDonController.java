package com.qlcafe.controller;

import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.HoaDon;
import com.qlcafe.view.bill.LichSuHoaDonPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class LichSuHoaDonController {

    private final LichSuHoaDonPanel view;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public LichSuHoaDonController(LichSuHoaDonPanel view) {
        this.view = view;
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnTim().addActionListener(e -> timHoaDon());

        view.getBtnLamMoi().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
            loadData();
        });

        view.getBtnXemChiTiet().addActionListener(e -> xemChiTiet());
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<HoaDon> danhSach = hoaDonDAO.getLichSuHoaDon();

        for (HoaDon hd : danhSach) {
            String thoiGianThanhToan = "";

            if (hd.getThoiGianThanhToan() != null) {
                thoiGianThanhToan = hd.getThoiGianThanhToan().format(formatter);
            }

            model.addRow(new Object[]{
                    hd.getHoaDonId(),
                    hd.getMaHoaDon(),
                    hd.getBanId() == null ? "Mang đi" : "Bàn ID: " + hd.getBanId(),
                    "Tài khoản ID: " + hd.getTaiKhoanId(),
                    thoiGianThanhToan,
                    hienThiTrangThai(hd.getTrangThai()),
                    hd.getTongTien()
            });
        }
    }

    private void timHoaDon() {
        String keyword = view.getTxtTimKiem().getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập mã hóa đơn cần tìm!");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        for (int i = 0; i < model.getRowCount(); i++) {
            String maHoaDon = model.getValueAt(i, 1).toString().toLowerCase();

            if (maHoaDon.contains(keyword)) {
                view.getTable().setRowSelectionInterval(i, i);
                view.getTable().scrollRectToVisible(
                        view.getTable().getCellRect(i, 0, true)
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(view, "Không tìm thấy hóa đơn!");
    }

    private void xemChiTiet() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn hóa đơn cần xem!");
            return;
        }

        int hoaDonId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        String maHoaDon = view.getTableModel().getValueAt(row, 1).toString();
        String tongTien = view.getTableModel().getValueAt(row, 6).toString();

        List<ChiTietHoaDon> chiTietList =
                chiTietHoaDonDAO.getByHoaDonId(hoaDonId);

        StringBuilder sb = new StringBuilder();

        sb.append("Chi tiết hóa đơn: ").append(maHoaDon).append("\n");
        sb.append("Tổng tiền: ").append(tongTien).append(" VNĐ\n");
        sb.append("---------------------------------\n");

        if (chiTietList.isEmpty()) {
            sb.append("Hóa đơn chưa có chi tiết món.");
        } else {
            for (ChiTietHoaDon ct : chiTietList) {
                sb.append("Mã đồ uống: ").append(ct.getDoUongId()).append("\n");
                sb.append("Số lượng: ").append(ct.getSoLuong()).append("\n");
                sb.append("Đơn giá: ").append(ct.getDonGia()).append(" VNĐ\n");
                sb.append("Thành tiền: ").append(ct.getThanhTien()).append(" VNĐ\n");
                sb.append("---------------------------------\n");
            }
        }

        JOptionPane.showMessageDialog(view, sb.toString());
    }

    private String hienThiTrangThai(String trangThaiDB) {
        if (trangThaiDB == null) {
            return "";
        }

        switch (trangThaiDB) {
            case "DaThanhToan":
                return "Đã thanh toán";
            case "DaHuy":
                return "Đã hủy";
            case "DangPhucVu":
                return "Đang phục vụ";
            default:
                return trangThaiDB;
        }
    }
}