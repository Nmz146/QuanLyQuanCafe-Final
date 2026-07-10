package com.qlcafe.view.menu;

import com.qlcafe.model.DoUong;
import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.util.HinhAnhDoUongHelper;
import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

// Menu dạng thẻ, mỗi loại đồ uống là một khu vực cuộn ngang riêng, không dùng JTable
public class MenuDoUongPanel extends JPanel {

    private static final int ANH_CARD_RONG = 130;
    private static final int ANH_CARD_CAO = 110;
    private static final int HANG_THE_CAO = ANH_CARD_CAO + 116;

    private final NumberFormat dinhDangTien = NumberFormat.getInstance(Locale.US);
    private JPanel khuVucNoiDung;
    private JScrollPane scrollNgoai;
    private JButton btnReset;
    private final List<JScrollPane> danhSachScrollNgang = new ArrayList<>();

    public MenuDoUongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("MENU ĐỒ UỐNG");

        JPanel thanhCongCu = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        Theme.trongSuot(thanhCongCu);
        btnReset = new JButton("Reset");
        Theme.styleNutNhat(btnReset);
        btnReset.setIcon(IconHelper.icon("refresh"));
        thanhCongCu.add(btnReset);

        JPanel top = new JPanel(new BorderLayout(0, 4));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(thanhCongCu, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        khuVucNoiDung = new JPanel();
        khuVucNoiDung.setLayout(new BoxLayout(khuVucNoiDung, BoxLayout.Y_AXIS));
        khuVucNoiDung.setBorder(new EmptyBorder(6, 2, 10, 2));
        Theme.trongSuot(khuVucNoiDung);

        scrollNgoai = new JScrollPane(khuVucNoiDung);
        scrollNgoai.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollNgoai.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        Theme.styleScrollPane(scrollNgoai);
        scrollNgoai.setBorder(null);
        scrollNgoai.getViewport().setOpaque(false);
        scrollNgoai.setOpaque(false);
        scrollNgoai.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollNgoai, BorderLayout.CENTER);
    }

    public JButton getBtnReset() {
        return btnReset;
    }

    // Vẽ lại toàn bộ menu, giữ nguyên thứ tự Map truyền vào
    public void hienThiMenu(Map<LoaiDoUong, List<DoUong>> duLieu) {
        khuVucNoiDung.removeAll();
        danhSachScrollNgang.clear();

        if (duLieu.isEmpty()) {
            JLabel lblRong = new JLabel("Hiện chưa có đồ uống nào đang bán.");
            lblRong.setFont(Theme.FONT_MENU);
            lblRong.setForeground(Theme.CHU_PHU);
            lblRong.setAlignmentX(Component.LEFT_ALIGNMENT);
            khuVucNoiDung.add(lblRong);
        } else {
            boolean dauTien = true;
            for (Map.Entry<LoaiDoUong, List<DoUong>> entry : duLieu.entrySet()) {
                if (!dauTien) {
                    khuVucNoiDung.add(taoDuongPhanCach());
                }
                dauTien = false;
                khuVucNoiDung.add(taoSection(entry.getKey(), entry.getValue()));
            }
        }

        khuVucNoiDung.revalidate();
        khuVucNoiDung.repaint();
    }

    /** Cuộn dọc toàn trang và cuộn ngang của mọi section về vị trí đầu. */
    public void cuonVeDau() {
        SwingUtilities.invokeLater(() -> {
            scrollNgoai.getVerticalScrollBar().setValue(0);
            for (JScrollPane sp : danhSachScrollNgang) {
                sp.getHorizontalScrollBar().setValue(0);
            }
        });
    }

    private Component taoDuongPhanCach() {
        JPanel bocNgoai = new JPanel(new BorderLayout());
        bocNgoai.setOpaque(false);
        bocNgoai.setBorder(new EmptyBorder(16, 0, 16, 0));
        bocNgoai.setAlignmentX(Component.LEFT_ALIGNMENT);
        bocNgoai.setMaximumSize(new Dimension(Integer.MAX_VALUE, 33));

        JSeparator sep = new JSeparator();
        sep.setForeground(Theme.VIEN);
        bocNgoai.add(sep, BorderLayout.CENTER);
        return bocNgoai;
    }

    private JPanel taoSection(LoaiDoUong loai, List<DoUong> danhSach) {
        JPanel section = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(section);
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, HANG_THE_CAO + 60));
        section.add(taoTieuDeSection(loai.getTenLoai()), BorderLayout.NORTH);

        JPanel hangThe = new JPanel();
        hangThe.setLayout(new BoxLayout(hangThe, BoxLayout.X_AXIS));
        hangThe.setBorder(new EmptyBorder(6, 2, 12, 2));
        Theme.trongSuot(hangThe);

        for (DoUong du : danhSach) {
            hangThe.add(new TheDoUong(du));
            hangThe.add(Box.createRigidArea(new Dimension(16, 0)));
        }

        JScrollPane scrollNgang = new JScrollPane(hangThe);
        scrollNgang.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollNgang.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        Theme.styleScrollPane(scrollNgang);
        scrollNgang.setBorder(null);
        scrollNgang.setOpaque(false);
        scrollNgang.getViewport().setOpaque(false);
        scrollNgang.setPreferredSize(new Dimension(10, HANG_THE_CAO));
        section.add(scrollNgang, BorderLayout.CENTER);
        danhSachScrollNgang.add(scrollNgang);

        return section;
    }

    // Dùng dấu "•" thay vì emoji (☕/🧋...) vì font Swing mặc định không có glyph, hiện ô vuông lỗi
    private JPanel taoTieuDeSection(String tenLoai) {
        JPanel hang = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        Theme.trongSuot(hang);

        JLabel lblCham = new JLabel("•");
        lblCham.setFont(Theme.FONT_TIEU_DE);
        lblCham.setForeground(Theme.VANG_DONG);

        JLabel lblTen = new JLabel(tenLoai);
        lblTen.setFont(Theme.FONT_TIEU_DE);
        lblTen.setForeground(Theme.CA_PHE_DAM);

        hang.add(lblCham);
        hang.add(lblTen);
        return hang;
    }

    /** Thẻ đồ uống: ảnh + tên + giá, bo góc, đổ bóng nhẹ, sáng lên khi hover. */
    private class TheDoUong extends JPanel {
        private static final int CARD_W = 156;
        private static final int CARD_H = 214;
        private boolean hover = false;

        TheDoUong(DoUong du) {
            setOpaque(false);
            setLayout(new BorderLayout(0, 6));
            setBorder(new EmptyBorder(12, 10, 12, 10));
            setPreferredSize(new Dimension(CARD_W, CARD_H));
            setMinimumSize(new Dimension(CARD_W, CARD_H));
            setMaximumSize(new Dimension(CARD_W, CARD_H));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText(du.getTenMon());

            JLabel lblAnh = new JLabel(HinhAnhDoUongHelper.anhThumbnail(du.getHinhAnh(), ANH_CARD_RONG, ANH_CARD_CAO, 12));
            lblAnh.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel lblTen = new JLabel("<html><div style='text-align:center;width:120px;'>"
                    + escapeHtml(du.getTenMon()) + "</div></html>");
            lblTen.setFont(Theme.FONT_MENU);
            lblTen.setForeground(Theme.CHU_CHINH);
            lblTen.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel lblGia = new JLabel(dinhDangTien.format(du.getDonGia()) + " VNĐ");
            lblGia.setFont(Theme.FONT_THUONG);
            lblGia.setForeground(Theme.CAM_2);
            lblGia.setHorizontalAlignment(SwingConstants.CENTER);

            JPanel chu = new JPanel();
            chu.setOpaque(false);
            chu.setLayout(new BoxLayout(chu, BoxLayout.Y_AXIS));
            lblTen.setAlignmentX(Component.CENTER_ALIGNMENT);
            lblGia.setAlignmentX(Component.CENTER_ALIGNMENT);
            chu.add(lblTen);
            chu.add(Box.createRigidArea(new Dimension(0, 4)));
            chu.add(lblGia);

            add(lblAnh, BorderLayout.NORTH);
            add(chu, BorderLayout.CENTER);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        private String escapeHtml(String s) {
            if (s == null) {
                return "";
            }
            return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(60, 45, 35, hover ? 30 : 16));
            g2.fillRoundRect(2, 4, w - 4, h - 4, 18, 18);

            g2.setColor(hover ? Theme.NEN_HOVER : Theme.NEN_THE);
            g2.fillRoundRect(0, 0, w - 2, h - 4, 18, 18);

            g2.setColor(hover ? Theme.VANG_DONG_SANG : Theme.VIEN);
            g2.setStroke(new BasicStroke(hover ? 1.6f : 1f));
            g2.drawRoundRect(0, 0, w - 3, h - 5, 18, 18);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}
