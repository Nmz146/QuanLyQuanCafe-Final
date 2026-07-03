package com.qlcafe.controller;

import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.HoaDon;
import com.qlcafe.view.bill.HoaDonPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class HoaDonController {

    private final HoaDonPanel view;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public HoaDonController(HoaDonPanel view) {
        this.view = view;
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();

        initEvents();
        loadData();
    }

    private void initEvents() {
        view.getBtnLamMoi().addActionListener(e -> loadData());
        view.getBtnXemChiTiet().addActionListener(e -> xemChiTietHoaDon());
    }

    private void loadData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<HoaDon> danhSach = hoaDonDAO.getAll();

        for (HoaDon hd : danhSach) {
            String thoiGianMo = "";

            if (hd.getThoiGianMo() != null) {
                thoiGianMo = hd.getThoiGianMo().format(formatter);
            }

            model.addRow(new Object[]{
                    hd.getHoaDonId(),
                    hd.getMaHoaDon(),
                    hd.getBanId() == null ? "Mang đi" : "Bàn ID: " + hd.getBanId(),
                    "Tài khoản ID: " + hd.getTaiKhoanId(),
                    thoiGianMo,
                    hienThiTrangThai(hd.getTrangThai()),
                    hd.getTongTien()
            });
        }
    }

    private void xemChiTietHoaDon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn hóa đơn cần xem!");
            return;
        }

        int hoaDonId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        String maHoaDon = view.getTableModel().getValueAt(row, 1).toString();

        List<ChiTietHoaDon> chiTietList =
                chiTietHoaDonDAO.getByHoaDonId(hoaDonId);

        if (chiTietList.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Hóa đơn này chưa có chi tiết món!");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Chi tiết hóa đơn: ").append(maHoaDon).append("\n\n");

        for (ChiTietHoaDon ct : chiTietList) {
            sb.append("Mã đồ uống: ").append(ct.getDoUongId()).append("\n");
            sb.append("Số lượng: ").append(ct.getSoLuong()).append("\n");
            sb.append("Đơn giá: ").append(ct.getDonGia()).append(" VNĐ\n");
            sb.append("Thành tiền: ").append(ct.getThanhTien()).append(" VNĐ\n");
            sb.append("-----------------------------\n");
        }

        JOptionPane.showMessageDialog(view, sb.toString());
    }

    private String hienThiTrangThai(String trangThaiDB) {
        if (trangThaiDB == null) {
            return "";
        }

        switch (trangThaiDB) {
            case "DangPhucVu":
                return "Đang phục vụ";
            case "DaThanhToan":
                return "Đã thanh toán";
            case "DaHuy":
                return "Đã hủy";
            default:
                return trangThaiDB;
        }
    }
}