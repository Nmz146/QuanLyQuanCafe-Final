package com.qlcafe.controller;

import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.HoaDonDAO;
import com.qlcafe.model.BanCafe;
import com.qlcafe.model.NhanVienDangPhucVu;
import com.qlcafe.util.Theme;
import com.qlcafe.view.bill.ThanhToanPanel;
import com.qlcafe.view.pos.POSPanel;
import com.qlcafe.view.table.SoDoBanPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Điều khiển Sơ đồ bàn: nạp dữ liệu bàn từ DB, tự xếp lưới cho bàn chưa có
 * tọa độ, xử lý click (mở order / thanh toán / đổi trạng thái) và kéo-thả
 * (lưu lại vị trí mới xuống DB).
 */
public class SoDoBanController {

    private final SoDoBanPanel view;
    private final BanCafeDAO banCafeDAO = new BanCafeDAO();
    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();

    private JPanel danhSachDangPhucVuPanel;

    private static final int SO_COT = 4;
    private static final int KHOANG_CACH_X = 170;
    private static final int KHOANG_CACH_Y = 140;
    private static final int LE_TRAI = 40;
    private static final int LE_TREN = 70;

    public SoDoBanController(SoDoBanPanel view) {
        this.view = view;

        view.setBanClickListener(this::xuLyClickBan);
        view.setViTriChangeListener(this::xuLyDoiViTri);

        reload();
    }

    public void reload() {
        List<BanCafe> danhSach = banCafeDAO.getAll();
        ganViTriMacDinhNeuChuaCo(danhSach);
        view.setDanhSachBan(danhSach);
        capNhatDanhSachDangPhucVu();
    }

    /**
     * Trả về panel tổng thể: Sơ đồ bàn ở giữa + khu vực "Nhân viên đang phục vụ"
     * cập nhật thời gian thực ở bên phải.
     */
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

    /**
     * Gán vị trí lưới cho các bàn chưa có tọa độ (mới thêm). Trước đây hàm này đếm
     * số bàn "chưa có vị trí" bắt đầu từ 0 cho mỗi lần gọi, nên bàn mới luôn rơi vào
     * đúng ô lưới đầu tiên - trùng vị trí với bàn đầu tiên đã có sẵn. Hai bàn chồng
     * lên nhau khiến việc click/kéo chỉ thao tác được trên bàn vẽ sau (khiến người
     * dùng tưởng nhầm "bàn 4 biến thành bàn 1"), và bàn mới coi như biến mất khỏi
     * sơ đồ vì bị bàn cũ che khuất. Sửa bằng cách bỏ qua các ô lưới đã có bàn thật
     * sự chiếm giữ (kể cả bàn đã bị kéo tay ra khỏi lưới mặc định).
     */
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
            moBanTrong(ban);
        } else if ("DangSuDung".equals(trangThai)) {
            moMenuBanDangPhucVu(ban);
        } else if ("DaDatTruoc".equals(trangThai)) {
            moMenuBanDatTruoc(ban);
        }
    }

    /**
     * Mở POS cho bàn trống để bắt đầu order. KHÔNG tự chuyển trạng thái bàn ở đây -
     * bàn chỉ thật sự chuyển "DangSuDung" khi POS ghi được món đầu tiên xuống DB
     * (xem POSController#themMon). Nếu nhân viên mở POS rồi đóng lại mà không thêm
     * món nào, bàn phải vẫn còn "Trong" chứ không bị kẹt ở trạng thái có vẻ bận.
     */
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
        String[] options = {"Khách đã đến (mở bàn)", "Hủy đặt trước", "Đóng"};

        int choice = JOptionPane.showOptionDialog(
                view,
                "Bàn \"" + ban.getTenBan() + "\" đang được đặt trước.",
                "Bàn đặt trước",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            // Không tự set "DangSuDung" ở đây - để POS chuyển trạng thái khi có món
            // thật sự được ghi xuống DB, tránh bàn bị kẹt "bận" mà không có hóa đơn nào.
            moPOSChoBan(ban);
        } else if (choice == 1) {
            banCafeDAO.updateTrangThai(ban.getBanId(), "Trong");
        }

        reload();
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
