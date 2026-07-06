package com.qlcafe.view;

import com.qlcafe.view.menu.DoUongPanel;
import com.qlcafe.view.menu.LoaiDoUongPanel;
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

    private JPanel contentPanel;
    private JPanel menuPanel;
    private JLabel lblDongHo;
    private Timer dongHoTimer;
    private final boolean laAdmin = Session.laAdmin();
    private final List<JButton> nutMenu = new ArrayList<>();
    private JButton nutDangChon;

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

        // Dừng Timer đồng hồ khi cửa sổ đóng (đăng xuất) để không rò rỉ Timer chạy nền
        // qua các lần đăng nhập lại.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (dongHoTimer != null) {
                    dongHoTimer.stop();
                }
            }
        });

        menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        //menuPanel.setPreferredSize(new Dimension(250, 0));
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

        // Thanh đồng hồ nằm ở contentWrap (KHÔNG nằm trong contentPanel) nên không bị
        // xóa mỗi khi showPanel() gọi contentPanel.removeAll() lúc chuyển màn hình.
        contentWrap.add(taoThanhDongHo(), BorderLayout.NORTH);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Theme.NEN_NOI_DUNG);
        contentWrap.add(contentPanel, BorderLayout.CENTER);

        //add(menuPanel, BorderLayout.WEST);
        JScrollPane menuScrollPane = new JScrollPane(menuPanel);
        menuScrollPane.setPreferredSize(new Dimension(250, 0));
        menuScrollPane.setBorder(null);
        menuScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menuScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        styleSidebarScrollBar(menuScrollPane);

        add(menuScrollPane, BorderLayout.WEST);
        add(contentWrap, BorderLayout.CENTER);

        // --- Sơ đồ bàn: mọi tài khoản đều thấy, đây là màn hình chủ đạo (đã tích hợp
        // sẵn bán hàng/order và thanh toán theo từng bàn nên không cần trang riêng) ---
        themNutMenu("Sơ đồ bàn", "table", e -> moSoDoBan());

        themNutMenu("Lịch sử hóa đơn", "receipt", e -> {
            LichSuHoaDonPanel panel = new LichSuHoaDonPanel();
            new LichSuHoaDonController(panel);
            showPanel(panel);
        });
        themNutMenu("Menu đồ uống", "coffee", e -> {
            DoUongPanel panel = new DoUongPanel();
            new DoUongController(panel);
            panel.setCheDoChiXem(!laAdmin);
            showPanel(panel);
        });
        themNutMenu("Ca làm việc", "schedule", e -> {
            CaLamPanel panel = new CaLamPanel();
            new CaLamController(panel);
            showPanel(panel);
        });

        if (laAdmin) {
            themTieuDeNhom("QUẢN TRỊ");
            themNutMenu("Loại đồ uống", "category", e -> {
                LoaiDoUongPanel panel = new LoaiDoUongPanel();
                new LoaiDoUongController(panel);
                showPanel(panel);
            });
            themNutMenu("Quản lý bàn", "restaurant_table", e -> {
                BanCafePanel panel = new BanCafePanel();
                new BanCafeController(panel);
                showPanel(panel);
            });
            themNutMenu("Nhân viên", "employee", e -> {
                NhanVienPanel panel = new NhanVienPanel();
                new NhanVienController(panel);
                showPanel(panel);
            });
            themNutMenu("Hóa đơn", "invoice", e -> {
                HoaDonPanel panel = new HoaDonPanel();
                new HoaDonController(panel);
                showPanel(panel);
            });
            themNutMenu("Thống kê doanh thu", "analytics", e -> {
                DoanhThuPanel panel = new DoanhThuPanel();
                new DoanhThuController(panel);
                showPanel(panel);
            });
            themNutMenu("Nhật ký hoạt động", "activity_history", e -> {
                NhatKyHoatDongPanel panel = new NhatKyHoatDongPanel();
                new NhatKyHoatDongController(panel);
                showPanel(panel);
            });
            themNutMenu("Khách hàng", "customer", e -> {
                KhachHangPanel panel = new KhachHangPanel();
                new KhachHangController(panel);
                showPanel(panel);
            });
            themNutMenu("Danh mục ca làm", "calendar", e -> {
                CaLamDanhMucPanel panel = new CaLamDanhMucPanel();
                new CaLamDanhMucController(panel);
                showPanel(panel);
            });
            themNutMenu("Tài khoản", "account", e -> {
                TaiKhoanPanel panel = new TaiKhoanPanel();
                new TaiKhoanController(panel);
                showPanel(panel);
            });
            themNutMenu("Vai trò / Phân quyền", "shield", e -> {
                VaiTroPanel panel = new VaiTroPanel();
                new VaiTroController(panel);
                showPanel(panel);
            });

            themTieuDeNhom("KHO & NHÀ CUNG CẤP");
            themNutMenu("Nguyên liệu", "ingredients", e -> {
                NguyenLieuPanel panel = new NguyenLieuPanel();
                new NguyenLieuController(panel);
                showPanel(panel);
            });
            themNutMenu("Nhà cung cấp", "supplier", e -> {
                NhaCungCapPanel panel = new NhaCungCapPanel();
                new NhaCungCapController(panel);
                showPanel(panel);
            });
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

        moSoDoBan();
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

    /**
     * Tạo nút menu sidebar, có thể kèm icon bên trái text (tenIcon = tên file icon
     * không đuôi trong resources/icons/, xem IconHelper). Truyền null cho tenIcon để
     * tạo nút không icon (giữ tương thích với các lời gọi themNutMenu 2 tham số cũ).
     * Giữ nguyên toàn bộ style Theme.styleNutMenu hiện có, chỉ bổ sung icon + canh trái.
     */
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

    /**
     * Thanh hiển thị ngày giờ hiện tại, đặt ở góc trên bên phải khu vực content (nằm
     * trong contentWrap, phía trên contentPanel) nên luôn hiển thị xuyên suốt mọi màn
     * hình mà không bị mất khi chuyển trang. Tự cập nhật mỗi giây bằng javax.swing.Timer.
     */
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
        if (!nutMenu.isEmpty()) {
            chonNutMenu(nutMenu.get(0));
        }
        SoDoBanPanel panel = new SoDoBanPanel();
        SoDoBanController controller = new SoDoBanController(panel);
        showPanel(controller.taoPanelTongThe());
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
