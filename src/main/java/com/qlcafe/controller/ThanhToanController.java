package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.HoaDon;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.bill.ThanhToanPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Window;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Điều khiển dialog "Thanh toán - Bàn ..." mở từ Sơ đồ bàn cho MỘT bàn cụ thể
 * (xem SoDoBanController#moThanhToanChoBan). Không có combo chọn hóa đơn - hóa
 * đơn "DangPhucVu" của đúng bàn đó được nạp thẳng từ DB qua chonHoaDonTheoBanId.
 */
public class ThanhToanController {

    private static final NumberFormat DINH_DANG_TIEN = NumberFormat.getInstance(Locale.US);

    private final ThanhToanPanel view;
    private final HoaDonDAO hoaDonDAO;
    private final ChiTietHoaDonDAO chiTietHoaDonDAO;
    private final BanCafeDAO banCafeDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    private HoaDon hoaDonHienTai;
    private double tongTienHienTai = 0;

    public ThanhToanController(ThanhToanPanel view) {
        this.view = view;
        this.hoaDonDAO = new HoaDonDAO();
        this.chiTietHoaDonDAO = new ChiTietHoaDonDAO();
        this.banCafeDAO = new BanCafeDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        initEvents();
        view.getBtnThanhToan().setEnabled(Session.hasPermission("POS_THANH_TOAN"));
    }

    private void initEvents() {
        view.getBtnDong().addActionListener(e -> dongDialog());
        view.getBtnThanhToan().addActionListener(e -> thanhToan());
    }

    /** Nạp hóa đơn "DangPhucVu" của đúng bàn vừa click trên Sơ đồ bàn, cùng chi tiết món. */
    public void chonHoaDonTheoBanId(int banId) {
        hoaDonHienTai = hoaDonDAO.getHoaDonDangPhucVuTheoBan(banId);

        if (hoaDonHienTai == null) {
            view.getTableModel().setRowCount(0);
            tongTienHienTai = 0;
            view.getLblTongTien().setText("Tổng tiền: 0 VNĐ");
            JOptionPane.showMessageDialog(view, "Bàn này chưa có hóa đơn đang phục vụ để thanh toán!");
            return;
        }

        loadChiTietHoaDon(hoaDonHienTai.getHoaDonId());
    }

    private void loadChiTietHoaDon(int hoaDonId) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<ChiTietHoaDon> danhSach = chiTietHoaDonDAO.getByHoaDonIdKemTenMon(hoaDonId);

        tongTienHienTai = 0;
        int stt = 1;

        for (ChiTietHoaDon ct : danhSach) {
            tongTienHienTai += ct.getThanhTien();

            model.addRow(new Object[]{
                    stt++,
                    ct.getTenMon(),
                    ct.getSoLuong(),
                    DINH_DANG_TIEN.format(ct.getDonGia()) + " VNĐ",
                    DINH_DANG_TIEN.format(ct.getThanhTien()) + " VNĐ"
            });
        }

        view.getLblTongTien().setText("Tổng tiền: " + DINH_DANG_TIEN.format(tongTienHienTai) + " VNĐ");
    }

    private void thanhToan() {
        if (hoaDonHienTai == null) {
            JOptionPane.showMessageDialog(view, "Không có hóa đơn để thanh toán!");
            return;
        }

        if (view.getTableModel().getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "Hóa đơn chưa có món!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận thanh toán hóa đơn " + hoaDonHienTai.getMaHoaDon()
                        + "?\nTổng tiền: " + DINH_DANG_TIEN.format(tongTienHienTai) + " VNĐ",
                "Xác nhận thanh toán",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        boolean thanhToanOK = hoaDonDAO.thanhToan(hoaDonHienTai.getHoaDonId(), tongTienHienTai);

        if (!thanhToanOK) {
            JOptionPane.showMessageDialog(view, "Thanh toán thất bại!");
            return;
        }

        if (hoaDonHienTai.getBanId() != null) {
            banCafeDAO.updateTrangThai(hoaDonHienTai.getBanId(), "Trong");
        }

        ghiNhatKy(hoaDonHienTai);

        JOptionPane.showMessageDialog(view, "Thanh toán thành công!");

        dongDialog();
    }

    private void ghiNhatKy(HoaDon hoaDon) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong("Thanh toán hóa đơn");
        log.setDoiTuong("hoa_don");
        log.setDoiTuongId(hoaDon.getHoaDonId());
        log.setNoiDung("Thanh toán hóa đơn " + hoaDon.getMaHoaDon()
                + " số tiền " + DINH_DANG_TIEN.format(tongTienHienTai) + " VNĐ");
        nhatKyDAO.insert(log);
    }

    /**
     * Đóng cửa sổ dialog chứa panel này (dùng cho cả nút "Đóng" và sau khi thanh toán
     * thành công). Dialog do SoDoBanController tạo bằng JDialog chung, nên đóng qua
     * Window ancestor thay vì giữ tham chiếu JDialog riêng - việc này cũng khiến lệnh
     * gọi setVisible(true) (modal) ở SoDoBanController trả về ngay, nhờ đó Sơ đồ bàn
     * và danh sách "đang phục vụ" tự động refresh() như đã có sẵn sau khi dialog đóng.
     */
    private void dongDialog() {
        Window cuaSo = SwingUtilities.getWindowAncestor(view);
        if (cuaSo != null) {
            cuaSo.dispose();
        }
    }
}
