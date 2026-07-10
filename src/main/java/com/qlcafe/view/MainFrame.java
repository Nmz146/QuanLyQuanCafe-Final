package com.qlcafe.view;

import com.qlcafe.view.menu.DoUongPanel;
import com.qlcafe.view.menu.LoaiDoUongPanel;
import com.qlcafe.view.menu.MenuDoUongPanel;
import com.qlcafe.view.table.BanCafePanel;
import com.qlcafe.view.table.SoDoBanPanel;
import com.qlcafe.view.employee.CaLamPanel;
import com.qlcafe.view.employee.CaLamDanhMucPanel;
import com.qlcafe.controller.SoDoBanController;
import com.qlcafe.controller.CaLamController;
import com.qlcafe.controller.CaLamDanhMucController;
import com.qlcafe.view.employee.NhanVienPanel;
import com.qlcafe.view.bill.HoaDonPanel;
import com.qlcafe.view.bill.LichSuHoaDonPanel;
import com.qlcafe.view.revenue.DoanhThuPanel;
import com.qlcafe.view.log.NhatKyHoatDongPanel;
import com.qlcafe.view.customer.KhachHangPanel;
import com.qlcafe.view.inventory.NguyenLieuPanel;
import com.qlcafe.view.inventory.PhieuNhapPanel;
import com.qlcafe.view.supplier.NhaCungCapPanel;
import com.qlcafe.view.account.TaiKhoanPanel;
import com.qlcafe.view.account.VaiTroPanel;
import com.qlcafe.controller.DangNhapController;
import com.qlcafe.controller.DoUongController;
import com.qlcafe.controller.LoaiDoUongController;
import com.qlcafe.controller.MenuDoUongController;
import com.qlcafe.controller.BanCafeController;
import com.qlcafe.controller.DoanhThuController;
import com.qlcafe.controller.HoaDonController;
import com.qlcafe.controller.LichSuHoaDonController;
import com.qlcafe.controller.NhanVienController;
import com.qlcafe.controller.NhatKyHoatDongController;
import com.qlcafe.controller.KhachHangController;
import com.qlcafe.controller.NguyenLieuController;
import com.qlcafe.controller.PhieuNhapController;
import com.qlcafe.controller.NhaCungCapController;
import com.qlcafe.controller.TaiKhoanController;
import com.qlcafe.controller.VaiTroController;
import com.qlcafe.dao.BanCafeDAO;
import com.qlcafe.dao.DatBanDAO;
import com.qlcafe.model.DatBan;
import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Session;
import com.qlcafe.util.Theme;


import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class MainFrame extends JFrame {

    private static final DateTimeFormatter DINH_DANG_DONG_HO =
            DateTimeFormatter.ofPattern("HH:mm:ss - dd/MM/yyyy");

    /** Khoảng cách đều giữa các mục menu trong sidebar. */
    private static final int KHOANG_CACH_MUC_MENU = 6;

    private static final int CHU_KY_KIEM_TRA_DAT_BAN_MS = 60_000;

    private JPanel contentPanel;
    private JPanel menuPanel;
    private JLabel lblDongHo;
    private Timer dongHoTimer;
    private Timer datBanTimer;
    private final boolean laAdmin = Session.laAdmin();
    private final List<JButton> nutMenu = new ArrayList<>();
    private JButton nutDangChon;

    private final DatBanDAO datBanDAO = new DatBanDAO();
    private final BanCafeDAO banCafeDAO = new BanCafeDAO();
    private SoDoBanController soDoBanController;

    public MainFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Quản lý quán cà phê");
        setSize(1280, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Theme.NEN_CHINH);

        // Dừng các Timer chạy nền khi đóng cửa sổ, tránh rò rỉ qua các lần đăng nhập lại
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dongHoTimer != null) {
                    dongHoTimer.stop();
                }
                if (datBanTimer != null) {
                    datBanTimer.stop();
                }
            }
        });

        menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(Theme.NEN_SIDEBAR);
        menuPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.VIEN),
                new EmptyBorder(22, 14, 20, 14)
        ));

        menuPanel.add(taoKhuVucChaoMung());
        menuPanel.add(Box.createRigidArea(new Dimension(0, 22)));

        JPanel contentWrap = new JPanel(new BorderLayout());
        contentWrap.setBackground(Theme.NEN_CHINH);
        contentWrap.setBorder(new EmptyBorder(18, 18, 18, 18));

        // Đặt ở contentWrap chứ không phải contentPanel để khỏi bị xóa khi chuyển màn hình
        contentWrap.add(taoThanhDongHo(), BorderLayout.NORTH);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Theme.NEN_NOI_DUNG);
        contentWrap.add(contentPanel, BorderLayout.CENTER);

        JScrollPane menuScrollPane = new JScrollPane(menuPanel);
        menuScrollPane.setPreferredSize(new Dimension(250, 0));
        menuScrollPane.setBorder(null);
        menuScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menuScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        styleSidebarScrollBar(menuScrollPane);

        add(menuScrollPane, BorderLayout.WEST);
        add(contentWrap, BorderLayout.CENTER);

        // Mỗi mục sidebar chỉ hiện khi có quyền tương ứng, không còn dựa cứng vào laAdmin
        if (co("BAN_XEM", "BAN_XEM_SO_DO", "POS_XEM")) {
            themNutMenu("Sơ đồ bàn", "table", e -> moSoDoBan());
        }

        if (co("LICH_SU_HOA_DON_XEM")) {
            themNutMenu("Lịch sử hóa đơn", "receipt", e -> {
                LichSuHoaDonPanel panel = new LichSuHoaDonPanel();
                new LichSuHoaDonController(panel);
                showPanel(panel);
            });
        }
        if (co("DO_UONG_XEM")) {
            themNutMenu("Menu đồ uống", "coffee", e -> {
                MenuDoUongPanel panel = new MenuDoUongPanel();
                new MenuDoUongController(panel);
                showPanel(panel);
            });
        }
        if (co("CA_LAM_XEM", "PHAN_CA_XEM")) {
            themNutMenu("Ca làm việc", "schedule", e -> {
                CaLamPanel panel = new CaLamPanel();
                new CaLamController(panel);
                showPanel(panel);
            });
        }

        boolean coMucQuanTri = co(
                "DO_UONG_THEM", "DO_UONG_SUA", "DO_UONG_XOA",
                "LOAI_DO_UONG_XEM", "BAN_THEM", "BAN_SUA", "BAN_XOA",
                "NHAN_VIEN_XEM", "HOA_DON_XEM", "THONG_KE_XEM", "NHAT_KY_XEM",
                "KHACH_HANG_XEM", "CA_LAM_XEM", "TAI_KHOAN_XEM", "VAI_TRO_XEM"
        );
        if (coMucQuanTri) {
            themTieuDeNhom("QUẢN TRỊ");
        }
        if (co("DO_UONG_THEM", "DO_UONG_SUA", "DO_UONG_XOA")) {
            themNutMenu("Quản lý đồ uống", "coffee", e -> {
                DoUongPanel panel = new DoUongPanel();
                new DoUongController(panel);
                showPanel(panel);
            });
        }
        if (co("LOAI_DO_UONG_XEM")) {
            themNutMenu("Loại đồ uống", "category", e -> {
                LoaiDoUongPanel panel = new LoaiDoUongPanel();
                new LoaiDoUongController(panel);
                showPanel(panel);
            });
        }
        if (co("BAN_THEM", "BAN_SUA", "BAN_XOA")) {
            themNutMenu("Quản lý bàn", "restaurant_table", e -> {
                BanCafePanel panel = new BanCafePanel();
                new BanCafeController(panel);
                showPanel(panel);
            });
        }
        if (co("NHAN_VIEN_XEM")) {
            themNutMenu("Nhân viên", "employee", e -> {
                NhanVienPanel panel = new NhanVienPanel();
                new NhanVienController(panel);
                showPanel(panel);
            });
        }
        if (co("HOA_DON_XEM")) {
            themNutMenu("Hóa đơn", "invoice", e -> {
                HoaDonPanel panel = new HoaDonPanel();
                new HoaDonController(panel);
                showPanel(panel);
            });
        }
        if (co("THONG_KE_XEM")) {
            themNutMenu("Thống kê doanh thu", "analytics", e -> {
                DoanhThuPanel panel = new DoanhThuPanel();
                new DoanhThuController(panel);
                showPanel(panel);
            });
        }
        if (co("NHAT_KY_XEM")) {
            themNutMenu("Nhật ký hoạt động", "activity_history", e -> {
                NhatKyHoatDongPanel panel = new NhatKyHoatDongPanel();
                new NhatKyHoatDongController(panel);
                showPanel(panel);
            });
        }
        if (co("KHACH_HANG_XEM")) {
            themNutMenu("Khách hàng", "customer", e -> {
                KhachHangPanel panel = new KhachHangPanel();
                new KhachHangController(panel);
                showPanel(panel);
            });
        }
        if (co("CA_LAM_XEM")) {
            themNutMenu("Danh mục ca làm", "calendar", e -> {
                CaLamDanhMucPanel panel = new CaLamDanhMucPanel();
                new CaLamDanhMucController(panel);
                showPanel(panel);
            });
        }
        if (co("TAI_KHOAN_XEM")) {
            themNutMenu("Tài khoản", "account", e -> {
                TaiKhoanPanel panel = new TaiKhoanPanel();
                new TaiKhoanController(panel);
                showPanel(panel);
            });
        }
        if (co("VAI_TRO_XEM")) {
            themNutMenu("Vai trò / Phân quyền", "shield", e -> {
                VaiTroPanel panel = new VaiTroPanel();
                new VaiTroController(panel);
                showPanel(panel);
            });
        }

        boolean coMucKho = co(
                "NGUYEN_LIEU_XEM", "NHA_CUNG_CAP_XEM", "PHIEU_NHAP_XEM"
        );
        if (coMucKho) {
            themTieuDeNhom("KHO & NHÀ CUNG CẤP");
        }
        if (co("NGUYEN_LIEU_XEM")) {
            themNutMenu("Nguyên liệu", "ingredients", e -> {
                NguyenLieuPanel panel = new NguyenLieuPanel();
                new NguyenLieuController(panel);
                showPanel(panel);
            });
        }
        if (co("NHA_CUNG_CAP_XEM")) {
            themNutMenu("Nhà cung cấp", "supplier", e -> {
                NhaCungCapPanel panel = new NhaCungCapPanel();
                new NhaCungCapController(panel);
                showPanel(panel);
            });
        }
        if (co("PHIEU_NHAP_XEM")) {
            themNutMenu("Phiếu nhập hàng", "warehouse", e -> {
                PhieuNhapPanel panel = new PhieuNhapPanel();
                new PhieuNhapController(panel);
                showPanel(panel);
            });
        }

        menuPanel.add(Box.createVerticalGlue());

        JSeparator duongKe = new JSeparator();
        duongKe.setForeground(Theme.VIEN);
        duongKe.setBackground(Theme.NEN_SIDEBAR);
        duongKe.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        menuPanel.add(duongKe);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnDangXuat = new JButton("Đăng xuất");
        Theme.styleNutMenu(btnDangXuat);
        Theme.danhDauNutNguyHiemSidebar(btnDangXuat);
        btnDangXuat.setIcon(IconHelper.icon("logout"));
        btnDangXuat.setIconTextGap(12);
        btnDangXuat.setHorizontalAlignment(SwingConstants.LEFT);
        btnDangXuat.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnDangXuat.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btnDangXuat.addActionListener(e -> dangXuat());
        menuPanel.add(btnDangXuat);

        moManHinhBanDau();
        khoiDongDatBanTimer();
    }

    // Kiểm tra đặt bàn quá giờ mỗi 60s, chạy nền bất kể màn hình nào đang mở
    private void khoiDongDatBanTimer() {
        datBanTimer = new Timer(CHU_KY_KIEM_TRA_DAT_BAN_MS, e -> kiemTraDatBanQuaGio());
        datBanTimer.start();
    }

    // Chuyển đặt bàn trễ giờ sang QuaGio, trả bàn về Trong - chỉ lấy đặt bàn còn DangCho
    // nên bàn đã báo rồi sẽ không bị báo lại lần 2
    private void kiemTraDatBanQuaGio() {
        List<DatBan> danhSachQuaGio = datBanDAO.getDatBanQuaGio(LocalDateTime.now());

        if (danhSachQuaGio.isEmpty()) {
            return;
        }

        StringBuilder thongBao = new StringBuilder();
        for (DatBan datBan : danhSachQuaGio) {
            datBanDAO.updateTrangThai(datBan.getDatBanId(), "QuaGio");
            banCafeDAO.updateTrangThai(datBan.getBanId(), "Trong");

            thongBao.append("Bàn ").append(datBan.getTenBan())
                    .append(" - khách ").append(datBan.getTenKhach())
                    .append(" đã quá giờ đặt bàn.\n");
        }

        JOptionPane.showMessageDialog(this, thongBao.toString().trim(),
                "Quá giờ đặt bàn", JOptionPane.WARNING_MESSAGE);

        if (soDoBanController != null) {
            soDoBanController.reload();
        }
    }

    // Bấm hộ nút sidebar đầu tiên mà tài khoản thấy được (không ép mở Sơ đồ bàn vì có
    // vai trò không có quyền xem bàn), nếu không có quyền nào thì hiện màn thông báo
    private void moManHinhBanDau() {
        if (!nutMenu.isEmpty()) {
            nutMenu.get(0).doClick();
        } else {
            JPanel thongBao = new JPanel(new BorderLayout());
            Theme.apDungNenToiChoPanel(thongBao);
            JLabel lbl = new JLabel(
                    "Tài khoản của bạn chưa được cấp quyền truy cập chức năng nào. "
                            + "Vui lòng liên hệ quản trị viên.",
                    SwingConstants.CENTER
            );
            lbl.setFont(Theme.FONT_MENU);
            lbl.setForeground(Theme.CHU_PHU);
            thongBao.add(lbl, BorderLayout.CENTER);
            showPanel(thongBao);
        }
    }

    /** true nếu tài khoản đang đăng nhập có ÍT NHẤT MỘT trong các mã quyền truyền vào. */
    private boolean co(String... maQuyenList) {
        for (String maQuyen : maQuyenList) {
            if (Session.hasPermission(maQuyen)) {
                return true;
            }
        }
        return false;
    }

    private JPanel taoKhuVucChaoMung() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Theme.NEN_SIDEBAR);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblLogo = new JLabel("CÀ PHÊ VIỆT");
        lblLogo.setFont(new Font("Cambria", Font.BOLD, 17));
        lblLogo.setForeground(Theme.VANG_DONG);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblLogo.setBorder(new EmptyBorder(0, 0, 18, 0));
        panel.add(lblLogo);

        JPanel theNguoiDung = new Theme.RoundedPanel(Theme.BO_GOC, Theme.NEN_THE);
        theNguoiDung.setLayout(new BoxLayout(theNguoiDung, BoxLayout.X_AXIS));
        theNguoiDung.setAlignmentX(Component.LEFT_ALIGNMENT);
        theNguoiDung.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        theNguoiDung.setBorder(new EmptyBorder(10, 10, 10, 10));

        theNguoiDung.add(taoAvatar(Session.getHoTen()));
        theNguoiDung.add(Box.createRigidArea(new Dimension(10, 0)));

        JPanel thongTin = new JPanel();
        thongTin.setOpaque(false);
        thongTin.setLayout(new BoxLayout(thongTin, BoxLayout.Y_AXIS));

        JLabel lblHoTen = new JLabel(Session.getHoTen());
        lblHoTen.setFont(Theme.FONT_MENU);
        lblHoTen.setForeground(Theme.CHU_CHINH);
        lblHoTen.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblVaiTro = new JLabel(Session.getTenVaiTro());
        lblVaiTro.setFont(Theme.FONT_PHU_DE);
        lblVaiTro.setForeground(Theme.CHU_PHU);
        lblVaiTro.setAlignmentX(Component.LEFT_ALIGNMENT);

        thongTin.add(lblHoTen);
        thongTin.add(lblVaiTro);

        theNguoiDung.add(thongTin);
        panel.add(theNguoiDung);

        return panel;
    }

    private JComponent taoAvatar(String hoTen) {
        String chuVietTat = layChuCaiDau(hoTen);
        JLabel avatar = new JLabel(chuVietTat, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.VANG_DONG);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setForeground(Color.WHITE);
        avatar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        avatar.setPreferredSize(new Dimension(40, 40));
        avatar.setMaximumSize(new Dimension(40, 40));
        avatar.setMinimumSize(new Dimension(40, 40));
        return avatar;
    }

    private String layChuCaiDau(String hoTen) {
        if (hoTen == null || hoTen.isBlank()) {
            return "?";
        }
        String[] phan = hoTen.trim().split("\\s+");
        String cuoi = phan[phan.length - 1];
        return cuoi.substring(0, 1).toUpperCase();
    }

    private void themTieuDeNhom(String tieuDe) {
        JLabel lbl = new JLabel(tieuDe);
        lbl.setFont(Theme.FONT_NHAN_NHO);
        lbl.setForeground(Theme.CHU_PHU);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(new EmptyBorder(16, 6, 8, 0));
        menuPanel.add(lbl);
    }

    private void themNutMenu(String label, java.awt.event.ActionListener action) {
        themNutMenu(label, null, action);
    }

    // tenIcon là tên file icon không đuôi trong resources/icons/, truyền null nếu không cần icon
    private void themNutMenu(String label, String tenIcon, java.awt.event.ActionListener action) {
        JButton btn = new JButton(label);
        Theme.styleNutMenu(btn);

        if (tenIcon != null) {
            btn.setIcon(IconHelper.icon(tenIcon));
            btn.setIconTextGap(12);
        }

        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.addActionListener(e -> {
            chonNutMenu(btn);
            action.actionPerformed(e);
        });
        nutMenu.add(btn);
        menuPanel.add(btn);
        menuPanel.add(Box.createRigidArea(new Dimension(0, KHOANG_CACH_MUC_MENU)));
    }

    // Thanh giờ đặt ở contentWrap nên không mất khi chuyển màn hình, tự cập nhật mỗi giây
    private JPanel taoThanhDongHo() {
        JPanel thanh = new JPanel(new BorderLayout());
        thanh.setOpaque(false);
        thanh.setBorder(new EmptyBorder(0, 0, 12, 4));

        lblDongHo = new JLabel();
        lblDongHo.setFont(Theme.FONT_MENU);
        lblDongHo.setForeground(Theme.CHU_PHU);
        lblDongHo.setHorizontalAlignment(SwingConstants.RIGHT);
        capNhatDongHo();

        thanh.add(lblDongHo, BorderLayout.EAST);

        dongHoTimer = new Timer(1000, e -> capNhatDongHo());
        dongHoTimer.start();

        return thanh;
    }

    private void capNhatDongHo() {
        lblDongHo.setText(LocalDateTime.now().format(DINH_DANG_DONG_HO));
    }

    private void chonNutMenu(JButton btnMoi) {
        if (nutDangChon != null) {
            Theme.datTrangThaiActive(nutDangChon, false);
        }
        Theme.datTrangThaiActive(btnMoi, true);
        nutDangChon = btnMoi;
    }

    private void moSoDoBan() {
        SoDoBanPanel panel = new SoDoBanPanel();
        soDoBanController = new SoDoBanController(panel);
        showPanel(soDoBanController.taoPanelTongThe());
    }

    private void dangXuat() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn đăng xuất không?",
                "Xác nhận đăng xuất",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            Session.dangXuat();
            dispose();

            LoginFrame loginFrame = new LoginFrame();
            new DangNhapController(loginFrame);
            loginFrame.setVisible(true);
        }
    }

    private void showPanel(JComponent panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    private void styleSidebarScrollBar(JScrollPane scrollPane) {
        JScrollBar verticalBar = scrollPane.getVerticalScrollBar();

        verticalBar.setUnitIncrement(16);
        verticalBar.setPreferredSize(new Dimension(8, 0));
        verticalBar.setBackground(Theme.NEN_SIDEBAR);

        verticalBar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = Theme.VANG_DONG;
                this.trackColor = Theme.NEN_SIDEBAR;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(Theme.VANG_DONG);
                g2.fillRoundRect(
                        thumbBounds.x + 1,
                        thumbBounds.y + 2,
                        thumbBounds.width - 2,
                        thumbBounds.height - 4,
                        8,
                        8
                );

                g2.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                g.setColor(Theme.NEN_SIDEBAR);
                g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
            }
        });
    }
}
