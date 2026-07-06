package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.ChiTietHoaDonDAO;
import com.qlcafe.dao.DoUongDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.ChiTietHoaDon;
import com.qlcafe.model.DoUong;
import com.qlcafe.model.HoaDon;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.util.Session;
import com.qlcafe.view.pos.POSPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Điều khiển màn hình POS/Bán hàng. Nguồn dữ liệu DUY NHẤT là database:
 * - Mỗi bàn tại một thời điểm chỉ có tối đa 1 hóa đơn ở trạng thái "DangPhucVu"
 *   (xem {@link HoaDonDAO#getHoaDonDangPhucVuTheoBan}).
 * - Chọn bàn nào thì nạp lại đúng hóa đơn + chi tiết hóa đơn của bàn đó từ DB.
 * - Không giữ giỏ hàng tạm trong RAM: mọi thao tác thêm/xóa món/thanh toán/làm mới
 *   đều ghi thẳng xuống DB rồi nạp lại bảng từ DB, nên tắt/mở lại app hay đổi bàn
 *   qua lại đều không mất dữ liệu và luôn khớp với Quản lý bàn/Hóa đơn/Doanh thu.
 */
public class POSController {

    private final POSPanel view;

    private final BanCafeDAO banCafeDAO = new BanCafeDAO();
    private final DoUongDAO doUongDAO = new DoUongDAO();
    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private final ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();
    private final NhatKyHoatDongDAO nhatKyDAO = new NhatKyHoatDongDAO();

    private final List<BanCafe> danhSachBan = new ArrayList<>();
    private final List<DoUong> danhSachDoUongDangBan = new ArrayList<>();
    private final Map<Integer, DoUong> doUongTheoId = new HashMap<>();

    /** Hóa đơn "DangPhucVu" của bàn/lượt đang chọn trên combo - null nếu bàn đang trống. */
    private HoaDon hoaDonHienTai;

    /** Ánh xạ dòng trong JTable -> chi_tiet_id thật trong DB, nạp lại mỗi lần load bảng. */
    private final List<Integer> chiTietIdTheoDong = new ArrayList<>();

    public POSController(POSPanel view) {
        this.view = view;
        initEvents();
        apDungPhanQuyen();
        loadBan();
        loadDoUong();
        taiHoaDonTheoBanDangChon();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThemMon().setEnabled(Session.hasPermission("POS_THEM_MON"));
        view.getBtnXoaMon().setEnabled(Session.hasPermission("POS_XOA_MON"));
        view.getBtnThanhToan().setEnabled(Session.hasPermission("POS_THANH_TOAN"));
        view.getBtnLamMoi().setEnabled(Session.hasPermission("POS_HUY_HOA_DON"));
    }

    private void initEvents() {
        view.getCboBan().addActionListener(e -> taiHoaDonTheoBanDangChon());
        view.getBtnThemMon().addActionListener(e -> themMon());
        view.getBtnXoaMon().addActionListener(e -> xoaMon());
        view.getBtnLamMoi().addActionListener(e -> lamMoiHoaDonBanHienTai());
        view.getBtnThanhToan().addActionListener(e -> thanhToan());
    }

    private void loadBan() {
        view.getCboBan().removeAllItems();
        danhSachBan.clear();

        view.getCboBan().addItem("0 - Mang đi");

        for (BanCafe ban : banCafeDAO.getAll()) {
            danhSachBan.add(ban);
            view.getCboBan().addItem(ban.getBanId() + " - " + ban.getTenBan());
        }
    }

    /**
     * Cho phép nơi khác (ví dụ Sơ đồ bàn) mở POS và chọn sẵn đúng bàn vừa click,
     * đồng thời nạp lại ngay hóa đơn đang phục vụ (nếu có) của bàn đó từ DB.
     */
    public void chonBanTheoId(int banId) {
        for (int i = 0; i < danhSachBan.size(); i++) {
            if (danhSachBan.get(i).getBanId() == banId) {
                view.getCboBan().setSelectedIndex(i + 1); // +1 vì mục 0 là "Mang đi"
                taiHoaDonTheoBanDangChon();
                return;
            }
        }
    }

    private void loadDoUong() {
        view.getCboDoUong().removeAllItems();
        danhSachDoUongDangBan.clear();
        doUongTheoId.clear();

        for (DoUong du : doUongDAO.getAll()) {
            doUongTheoId.put(du.getDoUongId(), du);

            if ("ConBan".equals(du.getTrangThai())) {
                danhSachDoUongDangBan.add(du);
                view.getCboDoUong().addItem(
                        du.getDoUongId() + " - " + du.getTenMon() + " - " + du.getDonGia()
                );
            }
        }
    }

    /**
     * Nạp lại đúng hóa đơn "DangPhucVu" (nếu có) của bàn đang chọn trên combo từ DB
     * rồi vẽ lại JTable. "Mang đi" luôn bắt đầu một hóa đơn mới (bàn null không thể
     * tra cứu lại vì có thể có nhiều đơn mang-đi đồng thời).
     */
    private void taiHoaDonTheoBanDangChon() {
        Object selected = view.getCboBan().getSelectedItem();

        if (selected == null) {
            hoaDonHienTai = null;
            view.getLblBanDangChon().setText("Hóa đơn:");
            capNhatBangTuHoaDonHienTai();
            return;
        }

        view.getLblBanDangChon().setText("Hóa đơn: " + selected);

        Integer banId = layBanIdDangChon();
        hoaDonHienTai = (banId != null) ? hoaDonDAO.getHoaDonDangPhucVuTheoBan(banId) : null;

        capNhatBangTuHoaDonHienTai();
    }

    /** Vẽ lại JTable + tổng tiền hoàn toàn từ chi_tiet_hoa_don trong DB (không dùng RAM). */
    private void capNhatBangTuHoaDonHienTai() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        chiTietIdTheoDong.clear();

        double tongTien = 0;

        if (hoaDonHienTai != null) {
            List<ChiTietHoaDon> chiTietList = chiTietHoaDonDAO.getByHoaDonId(hoaDonHienTai.getHoaDonId());
            int stt = 1;

            for (ChiTietHoaDon ct : chiTietList) {
                DoUong du = doUongTheoId.get(ct.getDoUongId());
                String tenMon = du != null ? du.getTenMon() : ("Món #" + ct.getDoUongId());

                model.addRow(new Object[]{
                        stt++,
                        tenMon,
                        ct.getSoLuong(),
                        ct.getDonGia(),
                        ct.getThanhTien()
                });

                chiTietIdTheoDong.add(ct.getChiTietId());
                tongTien += ct.getThanhTien();
            }
        }

        view.getLblTongTien().setText("Tổng tiền: " + tongTien + " VNĐ");
    }

    private void themMon() {
        int index = view.getCboDoUong().getSelectedIndex();

        if (index < 0 || index >= danhSachDoUongDangBan.size()) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn đồ uống!");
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

        DoUong du = danhSachDoUongDangBan.get(index);
        double thanhTien = soLuong * du.getDonGia();
        Integer banId = layBanIdDangChon();

        if (hoaDonHienTai == null) {
            HoaDon hd = new HoaDon();
            hd.setMaHoaDon("HD" + System.currentTimeMillis());
            hd.setBanId(banId);
            hd.setTaiKhoanId(Session.getTaiKhoanId());
            hd.setLoaiHoaDon(banId == null ? "MangDi" : "TaiQuan");
            hd.setTrangThai("DangPhucVu");
            hd.setTongTien(0);

            int hoaDonId = hoaDonDAO.insertAndReturnId(hd);

            if (hoaDonId == -1) {
                JOptionPane.showMessageDialog(view, "Tạo hóa đơn thất bại!");
                return;
            }

            hd.setHoaDonId(hoaDonId);
            hoaDonHienTai = hd;

            ghiNhatKy("Tạo hóa đơn", "hoa_don", hoaDonId, "Tạo hóa đơn " + hd.getMaHoaDon());
        }

        ChiTietHoaDon ct = new ChiTietHoaDon();
        ct.setHoaDonId(hoaDonHienTai.getHoaDonId());
        ct.setDoUongId(du.getDoUongId());
        ct.setSoLuong(soLuong);
        ct.setDonGia(du.getDonGia());
        ct.setThanhTien(thanhTien);

        if (!chiTietHoaDonDAO.insert(ct)) {
            JOptionPane.showMessageDialog(view, "Lưu chi tiết hóa đơn thất bại!");
            return;
        }

        capNhatTongTienTuDB(hoaDonHienTai.getHoaDonId());

        if (banId != null) {
            banCafeDAO.updateTrangThai(banId, "DangSuDung");
        }

        view.getTxtSoLuong().setText("");
        capNhatBangTuHoaDonHienTai();
    }

    private void xoaMon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn món cần xóa!");
            return;
        }

        if (hoaDonHienTai == null || row >= chiTietIdTheoDong.size()) {
            return;
        }

        int chiTietId = chiTietIdTheoDong.get(row);

        if (!chiTietHoaDonDAO.delete(chiTietId)) {
            JOptionPane.showMessageDialog(view, "Xóa món thất bại!");
            return;
        }

        int hoaDonId = hoaDonHienTai.getHoaDonId();
        List<ChiTietHoaDon> conLai = chiTietHoaDonDAO.getByHoaDonId(hoaDonId);

        if (conLai.isEmpty()) {
            // Hóa đơn không còn món nào -> hủy hóa đơn và trả bàn về Trống
            hoaDonDAO.huyHoaDon(hoaDonId);
            ghiNhatKy("Hủy hóa đơn", "hoa_don", hoaDonId, "Hủy hóa đơn do xóa hết món");

            Integer banId = layBanIdDangChon();
            if (banId != null) {
                banCafeDAO.updateTrangThai(banId, "Trong");
            }

            hoaDonHienTai = null;
        } else {
            double tong = 0;
            for (ChiTietHoaDon ct : conLai) {
                tong += ct.getThanhTien();
            }
            hoaDonDAO.updateTongTien(hoaDonId, tong);
            hoaDonHienTai.setTongTien(tong);
        }

        capNhatBangTuHoaDonHienTai();
    }

    /** Tính lại tổng tiền TỪ chi_tiet_hoa_don trong DB rồi ghi xuống hoa_don (tránh lệch số liệu). */
    private void capNhatTongTienTuDB(int hoaDonId) {
        double tong = 0;

        for (ChiTietHoaDon ct : chiTietHoaDonDAO.getByHoaDonId(hoaDonId)) {
            tong += ct.getThanhTien();
        }

        hoaDonDAO.updateTongTien(hoaDonId, tong);

        if (hoaDonHienTai != null && hoaDonHienTai.getHoaDonId() == hoaDonId) {
            hoaDonHienTai.setTongTien(tong);
        }
    }

    private void lamMoiHoaDonBanHienTai() {
        if (hoaDonHienTai == null) {
            JOptionPane.showMessageDialog(view, "Bàn này chưa có hóa đơn nào để làm mới!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn làm mới (hủy) hóa đơn của bàn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int hoaDonId = hoaDonHienTai.getHoaDonId();
        chiTietHoaDonDAO.deleteByHoaDonId(hoaDonId);
        hoaDonDAO.huyHoaDon(hoaDonId);
        ghiNhatKy("Hủy hóa đơn", "hoa_don", hoaDonId, "Làm mới/hủy hóa đơn " + hoaDonHienTai.getMaHoaDon());

        Integer banId = layBanIdDangChon();
        if (banId != null) {
            banCafeDAO.updateTrangThai(banId, "Trong");
        }

        hoaDonHienTai = null;
        view.getTxtSoLuong().setText("");
        capNhatBangTuHoaDonHienTai();
    }

    private void thanhToan() {
        if (hoaDonHienTai == null) {
            JOptionPane.showMessageDialog(view, "Hóa đơn chưa có món!");
            return;
        }

        List<ChiTietHoaDon> chiTietList = chiTietHoaDonDAO.getByHoaDonId(hoaDonHienTai.getHoaDonId());

        if (chiTietList.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Hóa đơn chưa có món!");
            return;
        }

        double tongTienChinhXac = 0;
        for (ChiTietHoaDon ct : chiTietList) {
            tongTienChinhXac += ct.getThanhTien();
        }

        Object banDangChon = view.getCboBan().getSelectedItem();
        Integer banId = layBanIdDangChon();

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận thanh toán " + banDangChon + "?\nTổng tiền: " + tongTienChinhXac + " VNĐ",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (!hoaDonDAO.thanhToan(hoaDonHienTai.getHoaDonId(), tongTienChinhXac)) {
            JOptionPane.showMessageDialog(view, "Thanh toán thất bại!");
            return;
        }

        ghiNhatKy("Thanh toán hóa đơn", "hoa_don", hoaDonHienTai.getHoaDonId(),
                "Thanh toán hóa đơn " + hoaDonHienTai.getMaHoaDon() + " số tiền " + tongTienChinhXac + " VNĐ");

        if (banId != null) {
            banCafeDAO.updateTrangThai(banId, "Trong");
        }

        JOptionPane.showMessageDialog(
                view,
                "Thanh toán thành công!\nMã hóa đơn: " + hoaDonHienTai.getMaHoaDon()
        );

        hoaDonHienTai = null;

        loadBan();
        loadDoUong();

        if (banId != null) {
            chonBanTheoId(banId);
        } else {
            view.getCboBan().setSelectedIndex(0);
            taiHoaDonTheoBanDangChon();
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

    private Integer layBanIdDangChon() {
        int selectedIndex = view.getCboBan().getSelectedIndex();

        if (selectedIndex <= 0) {
            return null;
        }

        int banIndex = selectedIndex - 1;

        if (banIndex >= 0 && banIndex < danhSachBan.size()) {
            return danhSachBan.get(banIndex).getBanId();
        }

        return null;
    }
}
