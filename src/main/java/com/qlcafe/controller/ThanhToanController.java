package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.DoUongDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.DoUong;
import com.qlcafe.model.HoaDon;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.bill.ThanhToanPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ThanhToanController {

    private final ThanhToanPanel view;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;
    private final BanCafeDAO banCafeDAO;
    private final DoUongDAO doUongDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    private final Map<String, HoaDon> hoaDonMap = new HashMap<>();
    private final Map<Integer, DoUong> doUongTheoId = new HashMap<>();

    private double tongTienHienTai = 0;
    private HoaDon hoaDonDangChon = null;

    public ThanhToanController(ThanhToanPanel view) {
        this.view = view;
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();
        this.banCafeDAO = new BanCafeDAO();
        this.doUongDAO = new DoUongDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        loadDoUong();
        loadHoaDonDangPhucVu();
    }

    private void loadDoUong() {
        doUongTheoId.clear();
        for (DoUong du : doUongDAO.getAll()) {
            doUongTheoId.put(du.getDoUongId(), du);
        }
    }

    private void initEvents() {
        view.getCboHoaDon().addActionListener(e -> chonHoaDon());

        view.getBtnTinhTienThua().addActionListener(e -> tinhTienThua());

        view.getBtnXacNhanThanhToan().addActionListener(e -> xacNhanThanhToan());

        view.getBtnLamMoi().addActionListener(e -> {
            lamMoi();
            loadHoaDonDangPhucVu();
        });
    }

    private void loadHoaDonDangPhucVu() {
        view.getCboHoaDon().removeAllItems();
        hoaDonMap.clear();

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<HoaDon> danhSach = hoaDonDAO.getAll();

        for (HoaDon hd : danhSach) {
            if ("DangPhucVu".equals(hd.getTrangThai())) {
                String item = hd.getHoaDonId()
                        + " - "
                        + hd.getMaHoaDon()
                        + " - "
                        + (hd.getBanId() == null ? "Mang đi" : "Bàn ID: " + hd.getBanId());

                view.getCboHoaDon().addItem(item);
                hoaDonMap.put(item, hd);
            }
        }

        if (view.getCboHoaDon().getItemCount() > 0) {
            view.getCboHoaDon().setSelectedIndex(0);
            chonHoaDon();
        } else {
            hoaDonDangChon = null;
            tongTienHienTai = 0;
            view.getLblTongTien().setText("Tổng tiền: 0 VNĐ");
            view.getLblTienThua().setText("Tiền thừa: 0 VNĐ");
        }
    }

    /**
     * Cho phép Sơ đồ bàn mở màn Thanh toán và chọn sẵn hóa đơn đang phục vụ của bàn vừa click.
     */
    public void chonHoaDonTheoBanId(int banId) {
        for (Map.Entry<String, HoaDon> entry : hoaDonMap.entrySet()) {
            HoaDon hd = entry.getValue();
            if (hd.getBanId() != null && hd.getBanId() == banId) {
                view.getCboHoaDon().setSelectedItem(entry.getKey());
                return;
            }
        }
    }

    private void chonHoaDon() {
        Object selected = view.getCboHoaDon().getSelectedItem();

        if (selected == null) {
            return;
        }

        String key = selected.toString();
        hoaDonDangChon = hoaDonMap.get(key);

        if (hoaDonDangChon == null) {
            return;
        }

        loadChiTietHoaDon(hoaDonDangChon.getHoaDonId());
    }

    private void loadChiTietHoaDon(int hoaDonId) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<ChiTietHoaDon> danhSach = chiTietHoaDonDAO.getByHoaDonId(hoaDonId);

        tongTienHienTai = 0;

        int stt = 1;

        for (ChiTietHoaDon ct : danhSach) {
            tongTienHienTai += ct.getThanhTien();

            DoUong du = doUongTheoId.get(ct.getDoUongId());
            String tenMon = du != null ? du.getTenMon() : ("Món #" + ct.getDoUongId());

            model.addRow(new Object[]{
                    stt++,
                    tenMon,
                    ct.getSoLuong(),
                    ct.getDonGia(),
                    ct.getThanhTien()
            });
        }

        view.getLblTongTien().setText("Tổng tiền: " + tongTienHienTai + " VNĐ");
        view.getLblTienThua().setText("Tiền thừa: 0 VNĐ");
        view.getTxtTienKhachDua().setText("");
    }

    private void tinhTienThua() {
        if (hoaDonDangChon == null) {
            JOptionPane.showMessageDialog(view, "Không có hóa đơn để thanh toán!");
            return;
        }

        String tienKhachDuaText = view.getTxtTienKhachDua().getText().trim();

        if (tienKhachDuaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tiền khách đưa!");
            return;
        }

        double tienKhachDua;

        try {
            tienKhachDua = Double.parseDouble(tienKhachDuaText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Tiền khách đưa phải là số!");
            return;
        }

        if (tienKhachDua < tongTienHienTai) {
            JOptionPane.showMessageDialog(view, "Tiền khách đưa chưa đủ!");
            return;
        }

        double tienThua = tienKhachDua - tongTienHienTai;

        view.getLblTienThua().setText("Tiền thừa: " + tienThua + " VNĐ");
    }

    private void xacNhanThanhToan() {
        if (hoaDonDangChon == null) {
            JOptionPane.showMessageDialog(view, "Không có hóa đơn để thanh toán!");
            return;
        }

        if (view.getTableModel().getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "Hóa đơn chưa có món!");
            return;
        }

        String tienKhachDuaText = view.getTxtTienKhachDua().getText().trim();

        if (tienKhachDuaText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tiền khách đưa!");
            return;
        }

        double tienKhachDua;

        try {
            tienKhachDua = Double.parseDouble(tienKhachDuaText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Tiền khách đưa phải là số!");
            return;
        }

        if (tienKhachDua < tongTienHienTai) {
            JOptionPane.showMessageDialog(view, "Tiền khách đưa chưa đủ!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận thanh toán hóa đơn "
                        + hoaDonDangChon.getMaHoaDon()
                        + "?\nTổng tiền: "
                        + tongTienHienTai
                        + " VNĐ",
                "Xác nhận thanh toán",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean thanhToanOK = hoaDonDAO.thanhToan(
                    hoaDonDangChon.getHoaDonId(),
                    tongTienHienTai
            );

            if (thanhToanOK) {
                if (hoaDonDangChon.getBanId() != null) {
                    banCafeDAO.updateTrangThai(
                            hoaDonDangChon.getBanId(),
                            "Trong"
                    );
                }

                NhatKyHoatDong log = new NhatKyHoatDong();
                log.setTaiKhoanId(Session.getTaiKhoanId());
                log.setHanhDong("Thanh toán hóa đơn");
                log.setDoiTuong("hoa_don");
                log.setDoiTuongId(hoaDonDangChon.getHoaDonId());
                log.setNoiDung("Thanh toán hóa đơn " + hoaDonDangChon.getMaHoaDon()
                        + " số tiền " + tongTienHienTai + " VNĐ");
                nhatKyDAO.insert(log);

                JOptionPane.showMessageDialog(view, "Thanh toán thành công!");

                lamMoi();
                loadHoaDonDangPhucVu();
            } else {
                JOptionPane.showMessageDialog(view, "Thanh toán thất bại!");
            }
        }
    }

    private void lamMoi() {
        view.getTxtTienKhachDua().setText("");
        view.getLblTienThua().setText("Tiền thừa: 0 VNĐ");

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        tongTienHienTai = 0;
        hoaDonDangChon = null;

        view.getLblTongTien().setText("Tổng tiền: 0 VNĐ");
    }
}