package com.qlcafe.util;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;


public class Theme {


    public static final Color NEN_CHINH = new Color(250, 247, 242);
    public static final Color NEN_SIDEBAR = new Color(255, 255, 255);
    public static final Color NEN_NOI_DUNG = new Color(250, 247, 242);
    public static final Color NEN_O_NHAP = new Color(255, 255, 255);

    public static final Color VANG_DONG = new Color(184, 122, 60);
    public static final Color VANG_DONG_SANG = new Color(212, 154, 90);

    public static final Color CHU_CHINH = new Color(45, 36, 31);
    public static final Color CHU_PHU = new Color(146, 134, 123);

    public static final Color XANH_LA = new Color(110, 175, 120);
    public static final Color DO = new Color(224, 90, 90);
    public static final Color VANG = new Color(232, 178, 74);

    // Bảng màu mở rộng
    public static final Color NEN_THE = new Color(255, 255, 255);
    public static final Color NEN_HOVER = new Color(247, 240, 232);
    public static final Color HANG_HOVER = new Color(250, 231, 209);
    public static final Color VIEN = new Color(230, 223, 213);
    public static final Color CA_PHE_DAM = new Color(74, 46, 35);
    public static final Color CA_PHE = new Color(150, 116, 89);
    public static final Color XANH_DUONG = new Color(59, 130, 246);
    public static final Color XANH_DUONG_NHAT = new Color(221, 235, 253);

    public static final Color CAM_1 = new Color(255, 179, 92);
    public static final Color CAM_2 = new Color(230, 126, 34);
    public static final Color DO_HONG_1 = new Color(255, 118, 118);
    public static final Color DO_HONG_2 = new Color(229, 62, 97);            // đỏ hồng đậm (gradient nguy hiểm - cuối)

    public static final Color TRANG_THAI_TRONG = new Color(129, 181, 118);
    public static final Color TRANG_THAI_DANG_SU_DUNG = new Color(222, 121, 95);
    public static final Color TRANG_THAI_DAT_TRUOC = new Color(129, 140, 214);

    private static final Color VO_HIEU_NHAT = new Color(245, 227, 210);
    private static final Color VO_HIEU_DAM = new Color(232, 205, 180);


    private static final String HO_SERIF = "Cambria";
    private static final String HO_SANS = "Segoe UI";

    public static final Font FONT_TIEU_DE = new Font(HO_SERIF, Font.BOLD, 24);
    public static final Font FONT_TIEU_DE_LON = new Font(HO_SERIF, Font.BOLD, 30);
    public static final Font FONT_HIEN_THI = ganGachChan(new Font(HO_SERIF, Font.ITALIC, 22));
    public static final Font FONT_PHU_DE = new Font(HO_SANS, Font.PLAIN, 13);
    public static final Font FONT_NHAN_NHO = new Font(HO_SANS, Font.BOLD, 11);
    public static final Font FONT_BANG_HEADER = new Font(HO_SANS, Font.BOLD, 13);
    public static final Font FONT_MENU = new Font(HO_SANS, Font.BOLD, 14);
    public static final Font FONT_THUONG = new Font(HO_SANS, Font.PLAIN, 14);

    private static Font ganGachChan(Font f) {
        Map<TextAttribute, Object> thuocTinh = new HashMap<>(f.getAttributes());
        thuocTinh.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        return f.deriveFont(thuocTinh);
    }


    public static final int BO_GOC = 14;
    public static final int BO_GOC_LON = 22;
    public static final int BO_GOC_NHO = 10;

    static {

        UIManager.put("ButtonUI", PillButtonUI.class.getName());

        UIManager.put("Panel.background", NEN_NOI_DUNG);
        UIManager.put("Label.foreground", CHU_CHINH);
        UIManager.put("Label.font", FONT_THUONG);
        UIManager.put("Button.font", FONT_THUONG);
        UIManager.put("Button.background", NEN_THE);
        UIManager.put("Button.foreground", CHU_CHINH);

        UIManager.put("OptionPane.background", NEN_NOI_DUNG);
        UIManager.put("OptionPane.messageForeground", CHU_CHINH);

        UIManager.put("ToolTip.background", NEN_THE);
        UIManager.put("ToolTip.foreground", CHU_CHINH);

        UIManager.put("TextField.background", NEN_O_NHAP);
        UIManager.put("TextField.foreground", CHU_CHINH);
        UIManager.put("TextField.caretForeground", CA_PHE_DAM);
        UIManager.put("TextField.selectionBackground", XANH_DUONG_NHAT);
        UIManager.put("TextField.selectionForeground", CHU_CHINH);
        UIManager.put("PasswordField.background", NEN_O_NHAP);
        UIManager.put("PasswordField.foreground", CHU_CHINH);
        UIManager.put("PasswordField.caretForeground", CA_PHE_DAM);
        UIManager.put("PasswordField.selectionBackground", XANH_DUONG_NHAT);
        UIManager.put("PasswordField.selectionForeground", CHU_CHINH);

        UIManager.put("ComboBox.background", NEN_O_NHAP);
        UIManager.put("ComboBox.foreground", CHU_CHINH);
        UIManager.put("ComboBox.selectionBackground", NEN_HOVER);
        UIManager.put("ComboBox.selectionForeground", CA_PHE_DAM);
        UIManager.put("ComboBox.buttonBackground", NEN_O_NHAP);

        UIManager.put("List.background", NEN_O_NHAP);
        UIManager.put("List.foreground", CHU_CHINH);
        UIManager.put("List.selectionBackground", NEN_HOVER);
        UIManager.put("List.selectionForeground", CA_PHE_DAM);

        UIManager.put("ScrollPane.background", NEN_NOI_DUNG);
        UIManager.put("Viewport.background", NEN_NOI_DUNG);

        UIManager.put("Table.background", Color.WHITE);
        UIManager.put("Table.foreground", CHU_CHINH);
        UIManager.put("Table.gridColor", VIEN);
        UIManager.put("Table.selectionBackground", XANH_DUONG);
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("TableHeader.background", CA_PHE_DAM);
        UIManager.put("TableHeader.foreground", Color.WHITE);
        UIManager.put("TableHeader.font", FONT_BANG_HEADER);
    }

    private Theme() {
    }




    public static void apDungNenToiChoPanel(JComponent panel) {
        panel.setBackground(NEN_NOI_DUNG);
        panel.setForeground(CHU_CHINH);
    }


    public static void trongSuot(JComponent... comps) {
        for (JComponent c : comps) {
            c.setOpaque(false);
        }
    }


    public static JLabel taoTieuDeTrang(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_HIEN_THI);
        lbl.setForeground(CHU_CHINH);
        lbl.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 0, 14, 0),
                BorderFactory.createMatteBorder(0, 0, 2, 0, CA_PHE_DAM)
        ));
        return lbl;
    }


    public static JLabel taoNhan(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(CHU_PHU);
        lbl.setFont(FONT_THUONG);
        return lbl;
    }


    public static JLabel taoNhanDam(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(CHU_CHINH);
        lbl.setFont(FONT_MENU);
        return lbl;
    }

    public static void styleNhan(JLabel... labels) {
        for (JLabel l : labels) {
            l.setForeground(CHU_PHU);
            l.setFont(FONT_THUONG);
        }
    }

    public static void styleNhanDam(JLabel... labels) {
        for (JLabel l : labels) {
            l.setForeground(CHU_CHINH);
            l.setFont(FONT_MENU);
        }
    }


    public static JPanel taoTheSoLieu(JLabel nhanSoLieu) {
        RoundedPanel the = new RoundedPanel(BO_GOC, Color.WHITE);
        the.setLayout(new BorderLayout());
        the.setBorder(new EmptyBorder(14, 20, 14, 20));

        nhanSoLieu.setFont(new Font(HO_SANS, Font.BOLD, 17));
        nhanSoLieu.setForeground(CA_PHE_DAM);

        the.add(nhanSoLieu, BorderLayout.CENTER);
        return the;
    }




    public static void styleNutMenu(JButton btn) {
        btn.setUI(new SidebarButtonUI());
        btn.putClientProperty("theme.active", Boolean.FALSE);
        btn.setFont(FONT_MENU);
        btn.setForeground(CHU_CHINH);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(12, 16, 12, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }


    public static void datTrangThaiActive(JButton btn, boolean active) {
        btn.putClientProperty("theme.active", active);
        btn.repaint();
    }


    public static void danhDauNutNguyHiemSidebar(JButton btn) {
        btn.putClientProperty("theme.danger", Boolean.TRUE);
        btn.repaint();
    }


    public static void styleNutChinh(JButton btn) {
        apDungBienTheNut(btn, "primary", Color.WHITE);
    }


    public static void styleNutPhu(JButton btn) {
        apDungBienTheNut(btn, "secondary", Color.WHITE);
    }


    public static void styleNutNguyHiem(JButton btn) {
        apDungBienTheNut(btn, "danger", Color.WHITE);
    }


    public static void styleNutNhat(JButton btn) {
        apDungBienTheNut(btn, "ghost", CHU_PHU);
    }

    private static void apDungBienTheNut(JButton btn, String bienThe, Color chu) {
        if (!(btn.getUI() instanceof PillButtonUI)) {
            btn.setUI(new PillButtonUI());
        }
        btn.putClientProperty("theme.variant", bienThe);
        btn.setForeground(chu);
        btn.setFont(FONT_MENU);
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.repaint();
    }

    // Ô nhập liệu / combo box

    /** Chiều cao tối thiểu dùng chung cho JTextField/JComboBox/JSpinner để chữ không bị cắt. */
    public static final int CHIEU_CAO_O_NHAP = 36;

    // Gọi SAU khi đã setFont/setBorder để getPreferredSize() tính đúng font/border mới
    private static void epChieuCaoToiThieu(JComponent comp) {
        Dimension pref = comp.getPreferredSize();
        int caoMoi = Math.max(pref.height, CHIEU_CAO_O_NHAP);
        comp.setPreferredSize(new Dimension(pref.width, caoMoi));

        Dimension min = comp.getMinimumSize();
        comp.setMinimumSize(new Dimension(min.width, caoMoi));
    }

    /** Style ô nhập liệu (JTextField/JPasswordField): nền trắng, viên thuốc, sáng xanh khi focus. */
    public static void styleONhap(JTextField field) {
        field.setBackground(NEN_O_NHAP);
        field.setForeground(CHU_CHINH);
        field.setCaretColor(CA_PHE_DAM);
        field.setFont(FONT_THUONG);
        field.setSelectionColor(XANH_DUONG_NHAT);
        field.setSelectedTextColor(CHU_CHINH);
        field.setBorder(vienONhap(false));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(vienONhap(true));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(vienONhap(false));
            }
        });
        epChieuCaoToiThieu(field);
    }

    private static Border vienONhap(boolean focus) {
        return BorderFactory.createCompoundBorder(
                new LineBorder(focus ? XANH_DUONG : VIEN, focus ? 2 : 1, true),
                new EmptyBorder(8, 14, 8, 14)
        );
    }

    /** Style combo box: nền trắng, mũi tên phẳng, danh sách sổ xuống đồng bộ màu. */
    public static void styleComboBox(JComboBox<?> combo) {
        combo.setUI(new FlatComboUI());
        combo.setBackground(NEN_O_NHAP);
        combo.setForeground(CHU_CHINH);
        combo.setFont(FONT_THUONG);
        combo.setBorder(new LineBorder(VIEN, 1, true));
        combo.setFocusable(true);
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                            boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setOpaque(true);
                lbl.setFont(FONT_THUONG);
                lbl.setBorder(new EmptyBorder(8, 12, 8, 12));
                lbl.setBackground(isSelected ? NEN_HOVER : Color.WHITE);
                lbl.setForeground(isSelected ? CA_PHE_DAM : CHU_CHINH);
                return lbl;
            }
        });
        epChieuCaoToiThieu(combo);
    }

    private static class FlatComboUI extends BasicComboBoxUI {
        @Override
        protected JButton createArrowButton() {
            JButton btn = new JButton("▾");
            btn.setUI(new BasicButtonUI());
            btn.setFont(new Font(HO_SANS, Font.PLAIN, 11));
            btn.setForeground(CHU_PHU);
            btn.setOpaque(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setBorder(new EmptyBorder(0, 4, 0, 10));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            return btn;
        }
    }

    /** Style JSpinner (ví dụ bộ chọn ngày) đồng bộ với JTextField/JComboBox trong form. */
    public static void styleSpinner(JSpinner spinner) {
        spinner.setFont(FONT_THUONG);
        spinner.setBorder(new LineBorder(VIEN, 1, true));
        spinner.setBackground(NEN_O_NHAP);

        if (spinner.getEditor() instanceof JSpinner.DefaultEditor editor) {
            JFormattedTextField textField = editor.getTextField();
            textField.setFont(FONT_THUONG);
            textField.setBackground(NEN_O_NHAP);
            textField.setForeground(CHU_CHINH);
            textField.setCaretColor(CA_PHE_DAM);
            textField.setBorder(new EmptyBorder(6, 10, 6, 6));
            textField.setHorizontalAlignment(SwingConstants.LEFT);
        }
        epChieuCaoToiThieu(spinner);
    }

    // Bảng dữ liệu (JTable) + JScrollPane

    /** Style bảng dữ liệu: nền trắng, header nâu cà phê đậm chữ trắng, chọn dòng xanh dương. */
    public static void styleBang(JTable table) {
        table.setBackground(Color.WHITE);
        table.setForeground(CHU_CHINH);
        table.setFont(FONT_THUONG);
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(XANH_DUONG);
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);
        table.setGridColor(VIEN);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean isSelected,
                                                             boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, VIEN),
                        new EmptyBorder(6, 14, 6, 14)
                ));
                lbl.setFont(FONT_THUONG);
                lbl.setOpaque(true);
                if (isSelected) {
                    lbl.setBackground(XANH_DUONG);
                    lbl.setForeground(Color.WHITE);
                } else if (row == layDongDangHover(t)) {
                    lbl.setBackground(HANG_HOVER);
                    lbl.setForeground(CHU_CHINH);
                } else {
                    lbl.setBackground(row % 2 == 0 ? Color.WHITE : NEN_HOVER);
                    lbl.setForeground(CHU_CHINH);
                }
                return lbl;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 42));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean isSelected,
                                                             boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                lbl.setOpaque(true);
                lbl.setBackground(CA_PHE_DAM);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(FONT_BANG_HEADER);
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                lbl.setBorder(new EmptyBorder(10, 14, 10, 14));
                return lbl;
            }
        });
    }

    private static int layDongDangHover(JTable t) {
        Object gt = t.getClientProperty("theme.hoverRow");
        return gt instanceof Integer ? (Integer) gt : -1;
    }

    // Opt-in: chỉ bảng nào gọi hàm này mới sáng dòng khi hover, gọi sau styleBang
    public static void themHieuUngHoverBang(JTable table) {
        table.putClientProperty("theme.hoverRow", -1);

        table.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (!Integer.valueOf(row).equals(table.getClientProperty("theme.hoverRow"))) {
                    table.putClientProperty("theme.hoverRow", row);
                    table.repaint();
                }
            }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                table.putClientProperty("theme.hoverRow", -1);
                table.repaint();
            }
        });
    }

    /** Style JScrollPane bọc bảng/danh sách: khung thẻ trắng bo góc đổ bóng nhẹ, thanh cuộn mảnh. */
    public static void styleScrollPane(JScrollPane sp) {
        sp.setBorder(new TheBorder());
        sp.setOpaque(false);
        sp.getViewport().setOpaque(true);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBackground(NEN_NOI_DUNG);

        sp.getVerticalScrollBar().setUI(new FlatScrollBarUI());
        sp.getVerticalScrollBar().setPreferredSize(new Dimension(10, 10));
        sp.getVerticalScrollBar().setUnitIncrement(16);

        sp.getHorizontalScrollBar().setUI(new FlatScrollBarUI());
        sp.getHorizontalScrollBar().setPreferredSize(new Dimension(10, 10));
        sp.getHorizontalScrollBar().setUnitIncrement(16);
    }

    /** Border tạo cảm giác "thẻ" (card) bo góc + đổ bóng mềm quanh viewport, dùng cho JScrollPane. */
    private static class TheBorder implements Border {
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(2, 2, 8, 6);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cardW = w - 8;
            int cardH = h - 10;

            g2.setColor(new Color(60, 45, 35, 20));
            g2.fillRoundRect(x + 1, y + 5, cardW, cardH, 16, 16);

            g2.setColor(VIEN);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(x + 1, y + 1, cardW, cardH, 16, 16);
            g2.dispose();
        }
    }

    private static class FlatScrollBarUI extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            this.thumbColor = new Color(196, 170, 140);
            this.trackColor = NEN_NOI_DUNG;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return nutRong();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return nutRong();
        }

        private JButton nutRong() {
            JButton btn = new JButton();
            btn.setUI(new BasicButtonUI());
            btn.setPreferredSize(new Dimension(0, 0));
            btn.setMinimumSize(new Dimension(0, 0));
            btn.setMaximumSize(new Dimension(0, 0));
            return btn;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(trackColor);
            g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
            g2.dispose();
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !c.isEnabled()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            int arc = Math.min(thumbBounds.width, thumbBounds.height);
            g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2,
                    thumbBounds.width - 4, thumbBounds.height - 4, arc, arc);
            g2.dispose();
        }
    }

    // UI nút bấm dạng viên thuốc (pill), đăng ký toàn cục

    public static class PillButtonUI extends BasicButtonUI {

        public static ComponentUI createUI(JComponent c) {
            return new PillButtonUI();
        }

        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            AbstractButton b = (AbstractButton) c;
            b.setOpaque(false);
            b.setBorderPainted(false);
            b.setContentAreaFilled(false);
            b.setFocusPainted(false);
            b.setRolloverEnabled(true);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.setBorder(new EmptyBorder(10, 22, 10, 22));
            b.setFont(FONT_THUONG);
            b.setForeground(CHU_CHINH);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            ButtonModel model = b.getModel();
            Object bienTheProp = b.getClientProperty("theme.variant");
            String bienThe = bienTheProp == null ? "mac_dinh" : bienTheProp.toString();

            int w = c.getWidth();
            int h = c.getHeight();
            int bankinh = h;

            boolean enabled = b.isEnabled();
            boolean hover = enabled && model.isRollover();
            boolean pressed = enabled && model.isPressed();

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            switch (bienThe) {
                case "primary" -> veGradient(g2, w, h, bankinh, CAM_1, CAM_2, hover, pressed, enabled);
                case "danger" -> veGradient(g2, w, h, bankinh, DO_HONG_1, DO_HONG_2, hover, pressed, enabled);
                case "secondary" -> vePhang(g2, w, h, bankinh, CA_PHE, hover, pressed, enabled);
                case "ghost" -> veGhost(g2, w, h, bankinh, hover, pressed);
                default -> veMacDinh(g2, w, h, bankinh, hover, pressed, enabled);
            }
            g2.dispose();

            super.paint(g, c);
        }

        private void veGradient(Graphics2D g2, int w, int h, int r, Color mau1, Color mau2,
                                 boolean hover, boolean pressed, boolean enabled) {
            Color a = mau1, b = mau2;
            if (!enabled) {
                a = VO_HIEU_NHAT;
                b = VO_HIEU_DAM;
            } else if (pressed) {
                a = toi(mau1, 16);
                b = toi(mau2, 16);
            } else if (hover) {
                a = sang(mau1, 10);
                b = sang(mau2, 10);
            }
            g2.setPaint(new GradientPaint(0, 0, a, w, 0, b));
            g2.fillRoundRect(0, 0, w, h, r, r);
        }

        private void vePhang(Graphics2D g2, int w, int h, int r, Color mau,
                              boolean hover, boolean pressed, boolean enabled) {
            Color nen = mau;
            if (!enabled) {
                nen = VO_HIEU_NHAT;
            } else if (pressed) {
                nen = toi(mau, 18);
            } else if (hover) {
                nen = sang(mau, 14);
            }
            g2.setColor(nen);
            g2.fillRoundRect(0, 0, w, h, r, r);
        }

        private void veGhost(Graphics2D g2, int w, int h, int r, boolean hover, boolean pressed) {
            if (pressed) {
                g2.setColor(NEN_HOVER);
                g2.fillRoundRect(0, 0, w, h, r, r);
            } else if (hover) {
                g2.setColor(toi(NEN_HOVER, 4));
                g2.fillRoundRect(0, 0, w, h, r, r);
            }
        }

        private void veMacDinh(Graphics2D g2, int w, int h, int r, boolean hover, boolean pressed, boolean enabled) {
            Color nen = !enabled ? VO_HIEU_NHAT : (pressed ? NEN_HOVER : (hover ? toi(NEN_THE, 6) : NEN_THE));
            g2.setColor(nen);
            g2.fillRoundRect(0, 0, w, h, r, r);
            g2.setColor(VIEN);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(1, 1, w - 2, h - 2, Math.max(0, r - 2), Math.max(0, r - 2));
        }
    }

    private static class SidebarButtonUI extends BasicButtonUI {
        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            AbstractButton b = (AbstractButton) c;
            b.setOpaque(false);
            b.setBorderPainted(false);
            b.setContentAreaFilled(false);
            b.setFocusPainted(false);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            boolean active = Boolean.TRUE.equals(b.getClientProperty("theme.active"));
            boolean nguyHiem = Boolean.TRUE.equals(b.getClientProperty("theme.danger"));
            ButtonModel model = b.getModel();

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (active) {
                g2.setColor(new Color(60, 45, 35, 18));
                g2.fillRoundRect(0, 2, c.getWidth() - 1, c.getHeight() - 2, 14, 14);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, c.getWidth() - 2, c.getHeight() - 2, 14, 14);
                g2.setColor(CAM_2);
                g2.fillRoundRect(0, 5, 4, c.getHeight() - 12, 4, 4);
                b.setForeground(CA_PHE_DAM);
            } else if (model.isRollover()) {
                g2.setColor(nguyHiem ? new Color(253, 233, 231) : NEN_HOVER);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 14, 14);
                b.setForeground(nguyHiem ? DO : CHU_CHINH);
            } else {
                b.setForeground(nguyHiem ? DO : CHU_PHU);
            }
            g2.dispose();

            super.paint(g, c);
        }
    }

    // Panel bo góc dùng cho thẻ (card), ví dụ khung đăng nhập, ô thống kê

    public static class RoundedPanel extends JPanel {
        private final int bankinh;
        private Color mauNen;
        private final boolean coVien;

        public RoundedPanel(int bankinh, Color mauNen) {
            this(bankinh, mauNen, true);
        }

        public RoundedPanel(int bankinh, Color mauNen, boolean coVien) {
            this.bankinh = bankinh;
            this.mauNen = mauNen;
            this.coVien = coVien;
            setOpaque(false);
        }

        public void setMauNen(Color mauNen) {
            this.mauNen = mauNen;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(60, 45, 35, 16));
            g2.fillRoundRect(2, 4, w - 4, h - 4, bankinh, bankinh);

            g2.setColor(mauNen);
            g2.fillRoundRect(0, 0, w - 2, h - 4, bankinh, bankinh);

            if (coVien) {
                g2.setColor(VIEN);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, w - 3, h - 5, bankinh, bankinh);
            }
            g2.dispose();

            super.paintComponent(g);
        }
    }

    // Tiện ích màu sắc

    private static int gioiHan(int v) {
        return Math.max(0, Math.min(255, v));
    }

    private static Color sang(Color c, int delta) {
        return new Color(gioiHan(c.getRed() + delta), gioiHan(c.getGreen() + delta), gioiHan(c.getBlue() + delta), c.getAlpha());
    }

    private static Color toi(Color c, int delta) {
        return sang(c, -delta);
    }
}
