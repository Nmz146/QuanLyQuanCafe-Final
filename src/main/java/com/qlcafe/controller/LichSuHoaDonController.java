package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.HoaDon;
import com.qlcafe.model.NhanVien;
import com.qlcafe.view.bill.LichSuHoaDonPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Dimension;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LichSuHoaDonController {

    private final LichSuHoaDonPanel view;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;
    private final BanCafeDAO banCafeDAO;
    private final NhanVienDAO nhanVienDAO;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final List<NhanVien> danhSachNhanVien = new ArrayList<>();
    private final List<BanCafe> danhSachBan = new ArrayList<>();

    public LichSuHoaDonController(LichSuHoaDonPanel view) {
        this.view = view;
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();
        this.banCafeDAO = new BanCafeDAO();
        this.nhanVienDAO = new NhanVienDAO();

        initEvents();
        loadBoLoc();
        loadData();
    }

    private void initEvents() {
        view.getBtnTim().addActionListener(e -> locHoaDon());
        view.getBtnLoc().addActionListener(e -> locHoaDon());

        view.getBtnLamMoi().addActionListener(e -> {
            view.getTxtTimKiem().setText("");
            view.getCboNhanVien().setSelectedIndex(0);
            view.getCboBan().setSelectedIndex(0);
            loadData();
        });

        view.getBtnXemChiTiet().addActionListener(e -> xemChiTiet());
    }

    private void loadBoLoc() {
        view.getCboNhanVien().removeAllItems();
        view.getCboNhanVien().addItem("0 - Tất cả nhân viên");
        danhSachNhanVien.clear();
        for (NhanVien nv : nhanVienDAO.getAll()) {
            danhSachNhanVien.add(nv);
            view.getCboNhanVien().addItem(nv.getNhanVienId() + " - " + nv.getHoTen());
        }

        view.getCboBan().removeAllItems();
        view.getCboBan().addItem("0 - Tất cả bàn");
        danhSachBan.clear();
        for (BanCafe ban : banCafeDAO.getAll()) {
            danhSachBan.add(ban);
            view.getCboBan().addItem(ban.getBanId() + " - " + ban.getTenBan());
        }
    }

    private void loadData() {
        hienThiDanhSach(hoaDonDAO.locHoaDon(true, null, null, null, null));
    }

    private void locHoaDon() {
        Integer nhanVienId = layIdDangChon(view.getCboNhanVien());
        Integer banId = layIdDangChon(view.getCboBan());
        LocalDate tuNgay = layNgayTuSpinner(view.getSpnTuNgay());
        LocalDate denNgay = layNgayTuSpinner(view.getSpnDenNgay());
        String keyword = view.getTxtTimKiem().getText().trim();

        if (tuNgay.isAfter(denNgay)) {
            JOptionPane.showMessageDialog(view, "Từ ngày phải trước hoặc bằng đến ngày!");
            return;
        }

        List<HoaDon> ketQua = hoaDonDAO.locHoaDon(true, tuNgay, denNgay, nhanVienId, banId, keyword);
        hienThiDanhSach(ketQua);

        if (ketQua.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Không tìm thấy hóa đơn phù hợp!");
        }
    }

    private void hienThiDanhSach(List<HoaDon> danhSach) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (HoaDon hd : danhSach) {
            String thoiGianThanhToan = hd.getThoiGianThanhToan() != null
                    ? hd.getThoiGianThanhToan().format(formatter) : "";

            model.addRow(new Object[]{
                    hd.getHoaDonId(),
                    hd.getMaHoaDon(),
                    hd.getBanId() == null ? "Mang đi" : "Bàn ID: " + hd.getBanId(),
                    hd.getTenNhanVien(),
                    thoiGianThanhToan,
                    hienThiTrangThai(hd.getTrangThai()),
                    hd.getTongTien()
            });
        }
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

        List<ChiTietHoaDon> chiTietList = chiTietHoaDonDAO.getByHoaDonIdKemTenMon(hoaDonId);

        String[] cols = {"Món", "Số lượng", "Đơn giá", "Thành tiền"};
        DefaultTableModel chiTietModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (ChiTietHoaDon ct : chiTietList) {
            chiTietModel.addRow(new Object[]{
                    ct.getTenMon(),
                    ct.getSoLuong(),
                    ct.getDonGia(),
                    ct.getThanhTien()
            });
        }

        JTable table = new JTable(chiTietModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(500, 220));

        JOptionPane.showMessageDialog(view, scrollPane, "Chi tiết hóa đơn " + maHoaDon, JOptionPane.PLAIN_MESSAGE);
    }

    private Integer layIdDangChon(JComboBox<String> combo) {
        Object selected = combo.getSelectedItem();
        if (selected == null) return null;

        try {
            int id = Integer.parseInt(selected.toString().split(" - ")[0]);
            return id == 0 ? null : id;
        } catch (Exception e) {
            return null;
        }
    }

    private LocalDate layNgayTuSpinner(JSpinner spinner) {
        Date d = (Date) spinner.getValue();
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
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
