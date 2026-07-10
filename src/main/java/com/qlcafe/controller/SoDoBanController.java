package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.DatBanDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.DatBan;
import com.qlcafe.model.NhanVienDangPhucVu;
import com.qlcafe.util.Session;
import com.qlcafe.util.Theme;
import com.qlcafe.view.bill.ThanhToanPanel;
import com.qlcafe.view.pos.POSPanel;
import com.qlcafe.view.table.DatBanDialog;
import com.qlcafe.view.table.SoDoBanPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Điều khiển Sơ đồ bàn: nạp bàn từ DB, tự xếp lưới cho bàn chưa có tọa độ,
// xử lý click và kéo-thả (lưu vị trí mới xuống DB)
public class SoDoBanController {

    private final SoDoBanPanel view;
    private final BanCafeDAO banCafeDAO = new BanCafeDAO();
    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private final DatBanDAO datBanDAO = new DatBanDAO();

    private JPanel danhSachDangPhucVuPanel;

    private static final int SO_COT = 4;
    private static final int KHOANG_CACH_X = 190;
    private static final int KHOANG_CACH_Y = 185;
    private static final int LE_TRAI = 40;
    private static final int LE_TREN = 70;
    private static final DateTimeFormatter DINH_DANG_GIO_HEN = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");

    public SoDoBanController(SoDoBanPanel view) {
        this.view = view;

        view.setBanClickListener(this::xuLyClickBan);
        view.setViTriChangeListener(this::xuLyDoiViTri);

        reload();
    }

    // Ưu tiên trạng thái: có hóa đơn DangPhucVu > có đặt bàn DangCho > trang_thai
    // thô trong DB, để tự sửa các bàn bị lệch trạng thái thay vì tin mù DB
    public void reload() {
        List<BanCafe> danhSach = banCafeDAO.getAll();
        ganViTriMacDinhNeuChuaCo(danhSach);

        Set<Integer> banDangPhucVu = hoaDonDAO.getBanIdDangPhucVu();

        Map<Integer, DatBan> datBanTheoBan = new HashMap<>();
        for (DatBan datBan : datBanDAO.getAllDangCho()) {
            datBanTheoBan.put(datBan.getBanId(), datBan);
        }

        for (BanCafe ban : danhSach) {
            if (banDangPhucVu.contains(ban.getBanId())) {
                if (!"DangSuDung".equals(ban.getTrangThai())) {
                    banCafeDAO.updateTrangThai(ban.getBanId(), "DangSuDung");
                    ban.setTrangThai("DangSuDung");
                }
            } else if (datBanTheoBan.containsKey(ban.getBanId())) {
                if (!"DaDatTruoc".equals(ban.getTrangThai())) {
                    banCafeDAO.updateTrangThai(ban.getBanId(), "DaDatTruoc");
                    ban.setTrangThai("DaDatTruoc");
                }
            }
        }

        view.setDanhSachBan(danhSach);
        view.setThongTinDatBan(datBanTheoBan);
        capNhatDanhSachDangPhucVu();
    }

    // Panel tổng thể: Sơ đồ bàn ở giữa + khu "Nhân viên đang phục vụ" bên phải
    public JPanel taoPanelTongThe() {
        JPanel tongThe = new JPanel(new BorderLayout(14, 0));
        tongThe.setBackground(Theme.NEN_NOI_DUNG);
        tongThe.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollBan = new JScrollPane(view);
        Theme.styleScrollPane(scrollBan);
        tongThe.add(scrollBan, BorderLayout.CENTER);

        danhSachDangPhucVuPanel = new Theme.RoundedPanel(Theme.BO_GOC, Color.WHITE);
        danhSachDangPhucVuPanel.setLayout(new BoxLayout(danhSachDangPhucVuPanel, BoxLayout.Y_AXIS));
        danhSachDangPhucVuPanel.setBorder(new EmptyBorder(16, 16, 16, 16));
        danhSachDangPhucVuPanel.setPreferredSize(new Dimension(230, 0));

        JScrollPane scrollDanhSach = new JScrollPane(danhSachDangPhucVuPanel);
        scrollDanhSach.setBorder(BorderFactory.createEmptyBorder());
        scrollDanhSach.setOpaque(false);
        scrollDanhSach.getViewport().setOpaque(false);
        tongThe.add(scrollDanhSach, BorderLayout.EAST);

        capNhatDanhSachDangPhucVu();

        return tongThe;
    }

    private void capNhatDanhSachDangPhucVu() {
        if (danhSachDangPhucVuPanel == null) {
            return;
        }

        danhSachDangPhucVuPanel.removeAll();

        JLabel tieuDe = new JLabel("ĐANG PHỤC VỤ");
        tieuDe.setFont(Theme.FONT_MENU);
        tieuDe.setForeground(Theme.VANG_DONG);
        tieuDe.setAlignmentX(Component.LEFT_ALIGNMENT);
        danhSachDangPhucVuPanel.add(tieuDe);
        danhSachDangPhucVuPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        List<NhanVienDangPhucVu> danhSach = hoaDonDAO.getDangPhucVuKemNhanVien();

        if (danhSach.isEmpty()) {
            JLabel trong = new JLabel("Chưa có bàn nào đang phục vụ.");
            trong.setForeground(Theme.CHU_PHU);
            trong.setFont(Theme.FONT_THUONG);
            trong.setAlignmentX(Component.LEFT_ALIGNMENT);
            danhSachDangPhucVuPanel.add(trong);
        } else {
            DateTimeFormatter dinhDangGio = DateTimeFormatter.ofPattern("HH:mm");

            for (NhanVienDangPhucVu item : danhSach) {
                String ban = (item.getTenBan() == null || item.getTenBan().isEmpty())
                        ? "Mang đi" : item.getTenBan();

                String gio = item.getThoiGianMo() != null
                        ? item.getThoiGianMo().format(dinhDangGio) : "";

                JLabel dong1 = new JLabel(item.getTenNhanVien());
                dong1.setForeground(Theme.CHU_CHINH);
                dong1.setFont(Theme.FONT_MENU);
                dong1.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel dong2 = new JLabel(ban + "  ·  " + gio);
                dong2.setForeground(Theme.CHU_PHU);
                dong2.setFont(Theme.FONT_THUONG);
                dong2.setAlignmentX(Component.LEFT_ALIGNMENT);

                danhSachDangPhucVuPanel.add(dong1);
                danhSachDangPhucVuPanel.add(dong2);
                danhSachDangPhucVuPanel.add(Box.createRigidArea(new Dimension(0, 12)));
            }
        }

        danhSachDangPhucVuPanel.revalidate();
        danhSachDangPhucVuPanel.repaint();
    }

    // Bug cũ: đếm ô lưới từ 0 mỗi lần gọi nên bàn mới luôn chồng lên bàn đầu tiên.
    // Giờ bỏ qua các ô đã có bàn thật chiếm (kể cả bàn đã kéo tay ra khỏi lưới mặc định).
    private void ganViTriMacDinhNeuChuaCo(List<BanCafe> danhSach) {
        java.util.Set<String> viTriDaDung = new java.util.HashSet<>();

        for (BanCafe ban : danhSach) {
            if (ban.getViTriX() != 0 || ban.getViTriY() != 0) {
                viTriDaDung.add(ban.getViTriX() + "," + ban.getViTriY());
            }
        }

        int slot = 0;

        for (BanCafe ban : danhSach) {
            if (ban.getViTriX() == 0 && ban.getViTriY() == 0) {
                int x, y;
                String key;

                do {
                    int cot = slot % SO_COT;
                    int hang = slot / SO_COT;
                    x = LE_TRAI + cot * KHOANG_CACH_X;
                    y = LE_TREN + hang * KHOANG_CACH_Y;
                    key = x + "," + y;
                    slot++;
                } while (viTriDaDung.contains(key));

                ban.setViTriX(x);
                ban.setViTriY(y);
                banCafeDAO.updateViTri(ban.getBanId(), x, y);
                viTriDaDung.add(key);
            }
        }
    }

    private void xuLyDoiViTri(BanCafe ban, int x, int y) {
        banCafeDAO.updateViTri(ban.getBanId(), x, y);
    }

    private void xuLyClickBan(BanCafe ban) {
        String trangThai = ban.getTrangThai();

        if ("Trong".equals(trangThai)) {
            moMenuBanTrong(ban);
        } else if ("DangSuDung".equals(trangThai)) {
            moMenuBanDangPhucVu(ban);
        } else if ("DaDatTruoc".equals(trangThai)) {
            moMenuBanDatTruoc(ban);
        }
    }

    /** Bàn trống: cho phép mở order ngay, hoặc đặt trước (nếu có quyền DAT_BAN_TAO). */
    private void moMenuBanTrong(BanCafe ban) {
        List<String> options = new ArrayList<>();
        List<Runnable> actions = new ArrayList<>();

        options.add("Order / Nhận bàn");
        actions.add(() -> moBanTrong(ban));

        if (Session.hasPermission("DAT_BAN_TAO")) {
            options.add("Đặt bàn trước");
            actions.add(() -> moDatBanTruoc(ban));
        }

        options.add("Đóng");
        actions.add(null);

        int choice = JOptionPane.showOptionDialog(
                view,
                "Bàn \"" + ban.getTenBan() + "\" đang trống. Bạn muốn làm gì?",
                "Bàn trống",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options.toArray(),
                options.get(0)
        );

        if (choice >= 0 && choice < actions.size() && actions.get(choice) != null) {
            actions.get(choice).run();
        }
    }

    // Không tự đổi trạng thái bàn ở đây - bàn chỉ chuyển DangSuDung khi POS ghi
    // được món đầu tiên (xem POSController#themMon), tránh kẹt bàn khi chưa order gì
    private void moBanTrong(BanCafe ban) {
        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Mở bàn \"" + ban.getTenBan() + "\" để bắt đầu order?",
                "Mở bàn",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        moPOSChoBan(ban);
        reload();
    }

    /** Mở dialog đặt bàn trước; sau khi lưu thành công, chuyển ban_cafe.trang_thai = DaDatTruoc. */
    private void moDatBanTruoc(BanCafe ban) {
        if (datBanDAO.getDatBanDangChoByBanId(ban.getBanId()) != null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Bàn này đã có một đặt trước đang chờ, không thể đặt thêm.",
                    "Không thể đặt bàn",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if ("DangSuDung".equals(ban.getTrangThai())) {
            JOptionPane.showMessageDialog(
                    view,
                    "Bàn đang phục vụ, không thể đặt trước.",
                    "Không thể đặt bàn",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Window owner = SwingUtilities.getWindowAncestor(view);
        DatBanDialog dialog = new DatBanDialog(owner, ban);
        dialog.setVisible(true);

        if (!dialog.isDaXacNhan()) {
            return;
        }

        DatBan datBan = dialog.getKetQua();
        datBan.setBanId(ban.getBanId());

        boolean ok = datBanDAO.insert(datBan);
        if (ok) {
            banCafeDAO.updateTrangThai(ban.getBanId(), "DaDatTruoc");
        } else {
            JOptionPane.showMessageDialog(view, "Lưu đặt bàn thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        reload();
    }

    private void moMenuBanDangPhucVu(BanCafe ban) {
        String[] options = {"Thêm món / Xem đơn", "Thanh toán", "Đóng"};

        int choice = JOptionPane.showOptionDialog(
                view,
                "Bàn \"" + ban.getTenBan() + "\" đang phục vụ.\nBạn muốn làm gì?",
                "Bàn đang phục vụ",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            moPOSChoBan(ban);
        } else if (choice == 1) {
            moThanhToanChoBan(ban);
        }

        reload();
    }

    private void moMenuBanDatTruoc(BanCafe ban) {
        DatBan datBan = datBanDAO.getDatBanDangChoByBanId(ban.getBanId());

        List<String> options = new ArrayList<>();
        List<Runnable> actions = new ArrayList<>();

        if (Session.hasPermission("DAT_BAN_NHAN_BAN")) {
            options.add("Nhận bàn");
            actions.add(() -> nhanBan(ban, datBan));
        }
        if (datBan != null) {
            options.add("Xem thông tin đặt bàn");
            actions.add(() -> xemThongTinDatBan(ban, datBan));
        }
        if (Session.hasPermission("DAT_BAN_HUY")) {
            options.add("Hủy đặt bàn");
            actions.add(() -> huyDatBan(ban, datBan));
        }
        options.add("Đóng");
        actions.add(null);

        String moTa = datBan != null
                ? "Bàn \"" + ban.getTenBan() + "\" đang được đặt trước bởi " + datBan.getTenKhach() + "."
                : "Bàn \"" + ban.getTenBan() + "\" đang được đặt trước.";

        int choice = JOptionPane.showOptionDialog(
                view,
                moTa,
                "Bàn đặt trước",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options.toArray(),
                options.get(0)
        );

        if (choice >= 0 && choice < actions.size() && actions.get(choice) != null) {
            actions.get(choice).run();
        }

        reload();
    }

    /** Khách đã đến: đánh dấu đặt bàn đã nhận, chuyển bàn sang DangSuDung rồi mở POS. */
    private void nhanBan(BanCafe ban, DatBan datBan) {
        if (datBan != null) {
            datBanDAO.nhanBan(datBan.getDatBanId());
        }
        banCafeDAO.updateTrangThai(ban.getBanId(), "DangSuDung");
        moPOSChoBan(ban);
    }

    private void huyDatBan(BanCafe ban, DatBan datBan) {
        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Hủy đặt bàn trước cho \"" + ban.getTenBan() + "\"?",
                "Xác nhận hủy đặt bàn",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (datBan != null) {
            datBanDAO.huyDatBan(datBan.getDatBanId());
        }
        banCafeDAO.updateTrangThai(ban.getBanId(), "Trong");
    }

    private void xemThongTinDatBan(BanCafe ban, DatBan datBan) {
        String gioHen = datBan.getThoiGianDat() != null ? datBan.getThoiGianDat().format(DINH_DANG_GIO_HEN) : "";

        String thongTin = "Bàn: " + ban.getTenBan() + "\n"
                + "Khách: " + datBan.getTenKhach() + "\n"
                + "SĐT: " + datBan.getSoDienThoai() + "\n"
                + (datBan.getSoNguoi() != null ? "Số người: " + datBan.getSoNguoi() + "\n" : "")
                + "Giờ hẹn: " + gioHen + "\n"
                + (datBan.getGhiChu() != null && !datBan.getGhiChu().isEmpty() ? "Ghi chú: " + datBan.getGhiChu() : "");

        JOptionPane.showMessageDialog(view, thongTin, "Thông tin đặt bàn", JOptionPane.INFORMATION_MESSAGE);
    }

    private void moPOSChoBan(BanCafe ban) {
        POSPanel panel = new POSPanel();
        POSController controller = new POSController(panel);
        controller.chonBanTheoId(ban.getBanId());

        hienThiTrongDialog(panel, "Order - " + ban.getTenBan());
    }

    private void moThanhToanChoBan(BanCafe ban) {
        ThanhToanPanel panel = new ThanhToanPanel();
        ThanhToanController controller = new ThanhToanController(panel);
        controller.chonHoaDonTheoBanId(ban.getBanId());

        hienThiTrongDialog(panel, "Thanh toán - " + ban.getTenBan());
    }

    private void hienThiTrongDialog(JPanel noiDung, String tieuDe) {
        Window owner = SwingUtilities.getWindowAncestor(view);
        JDialog dialog = new JDialog(owner, tieuDe, Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setContentPane(noiDung);
        dialog.setSize(900, 600);
        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
    }
}
