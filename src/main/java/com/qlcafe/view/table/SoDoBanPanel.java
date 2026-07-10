package com.qlcafe.view.table;

import com.qlcafe.model.BanCafe;
import com.qlcafe.model.DatBan;
import com.qlcafe.util.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Mỗi bàn là 1 ô vẽ tay, màu theo trạng thái. Click báo controller, kéo-thả đổi vị trí (lưu qua controller)
public class SoDoBanPanel extends JPanel {

    public static final int TABLE_W = 150;
    public static final int TABLE_H = 140;
    private static final int DRAG_THRESHOLD = 6;
    private static final DateTimeFormatter DINH_DANG_GIO_HEN = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");

    private List<BanCafe> danhSachBan = new ArrayList<>();
    private Map<Integer, DatBan> datBanTheoBanId = new HashMap<>();

    private BanCafe banDangTuong = null;   // bàn đang được nhấn/kéo
    private int dragOffsetX, dragOffsetY;
    private int mouseDownX, mouseDownY;
    private boolean daKeo = false;

    public interface BanClickListener {
        void onBanClick(BanCafe ban);
    }

    public interface ViTriChangeListener {
        void onViTriChange(BanCafe ban, int viTriX, int viTriY);
    }

    private BanClickListener banClickListener;
    private ViTriChangeListener viTriChangeListener;

    public SoDoBanPanel() {
        setBackground(Theme.NEN_NOI_DUNG);
        setPreferredSize(new Dimension(900, 650));

        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                BanCafe ban = timBanTaiDiem(e.getX(), e.getY());
                banDangTuong = ban;
                daKeo = false;
                mouseDownX = e.getX();
                mouseDownY = e.getY();

                if (ban != null) {
                    dragOffsetX = e.getX() - ban.getViTriX();
                    dragOffsetY = e.getY() - ban.getViTriY();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (banDangTuong == null) {
                    return;
                }

                if (daKeo) {
                    // Giới hạn không cho kéo bàn ra ngoài panel
                    int x = Math.max(0, Math.min(banDangTuong.getViTriX(), getWidth() - TABLE_W));
                    int y = Math.max(0, Math.min(banDangTuong.getViTriY(), getHeight() - TABLE_H));
                    banDangTuong.setViTriX(x);
                    banDangTuong.setViTriY(y);

                    if (viTriChangeListener != null) {
                        viTriChangeListener.onViTriChange(banDangTuong, x, y);
                    }
                } else if (banClickListener != null) {
                    banClickListener.onBanClick(banDangTuong);
                }

                banDangTuong = null;
                daKeo = false;
                repaint();
            }
        };

        MouseMotionAdapter motionAdapter = new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (banDangTuong == null) {
                    return;
                }

                if (Math.abs(e.getX() - mouseDownX) > DRAG_THRESHOLD
                        || Math.abs(e.getY() - mouseDownY) > DRAG_THRESHOLD) {
                    daKeo = true;
                }

                if (daKeo) {
                    int newX = e.getX() - dragOffsetX;
                    int newY = e.getY() - dragOffsetY;

                    newX = Math.max(0, Math.min(newX, getWidth() - TABLE_W));
                    newY = Math.max(0, Math.min(newY, getHeight() - TABLE_H));

                    banDangTuong.setViTriX(newX);
                    banDangTuong.setViTriY(newY);
                    repaint();
                }
            }
        };

        addMouseListener(mouseAdapter);
        addMouseMotionListener(motionAdapter);
    }

    public void setDanhSachBan(List<BanCafe> danhSachBan) {
        this.danhSachBan = danhSachBan;
        repaint();
    }

    /** Bàn nào đang có đặt trước "DangCho" thì kèm tên khách/SĐT/giờ hẹn hiển thị trên card. */
    public void setThongTinDatBan(Map<Integer, DatBan> datBanTheoBanId) {
        this.datBanTheoBanId = datBanTheoBanId != null ? datBanTheoBanId : new HashMap<>();
        repaint();
    }

    public void setBanClickListener(BanClickListener listener) {
        this.banClickListener = listener;
    }

    public void setViTriChangeListener(ViTriChangeListener listener) {
        this.viTriChangeListener = listener;
    }

    private BanCafe timBanTaiDiem(int x, int y) {
        // Duyệt ngược để ưu tiên bàn vẽ sau (nằm trên) khi các bàn chồng nhau
        for (int i = danhSachBan.size() - 1; i >= 0; i--) {
            BanCafe ban = danhSachBan.get(i);
            Rectangle rect = new Rectangle(ban.getViTriX(), ban.getViTriY(), TABLE_W, TABLE_H);
            if (rect.contains(x, y)) {
                return ban;
            }
        }
        return null;
    }

    private Color mauTheoTrangThai(String trangThai) {
        if (trangThai == null) {
            return Theme.CHU_PHU;
        }
        return switch (trangThai) {
            case "Trong" -> Theme.TRANG_THAI_TRONG;
            case "DangSuDung" -> Theme.TRANG_THAI_DANG_SU_DUNG;
            case "DaDatTruoc" -> Theme.TRANG_THAI_DAT_TRUOC;
            default -> Theme.CHU_PHU;
        };
    }

    private String nhanTrangThai(String trangThai) {
        if (trangThai == null) {
            return "";
        }
        return switch (trangThai) {
            case "Trong" -> "Trống";
            case "DangSuDung" -> "Đang phục vụ";
            case "DaDatTruoc" -> "Đặt trước";
            default -> trangThai;
        };
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        veChuThich(g2);

        for (BanCafe ban : danhSachBan) {
            veBan(g2, ban);
        }
    }

    private void veChuThich(Graphics2D g2) {
        int x = 15, y = 15;
        String[][] chuThich = {
                {"Trong", "Bàn trống"},
                {"DangSuDung", "Đang phục vụ"},
                {"DaDatTruoc", "Đặt trước"}
        };

        g2.setFont(Theme.FONT_THUONG.deriveFont(13f));
        for (String[] item : chuThich) {
            g2.setColor(mauTheoTrangThai(item[0]));
            g2.fillRoundRect(x, y, 18, 18, 6, 6);
            g2.setColor(Theme.VIEN);
            g2.drawRoundRect(x, y, 18, 18, 6, 6);
            g2.setColor(Theme.CHU_PHU);
            g2.drawString(item[1], x + 26, y + 14);
            x += 150;
        }
    }

    private void veBan(Graphics2D g2, BanCafe ban) {
        int x = ban.getViTriX();
        int y = ban.getViTriY();

        Color mau = mauTheoTrangThai(ban.getTrangThai());

        g2.setColor(new Color(60, 45, 35, 35));
        g2.fillRoundRect(x + 3, y + 5, TABLE_W, TABLE_H, 18, 18);

        g2.setColor(mau);
        g2.fillRoundRect(x, y, TABLE_W, TABLE_H, 18, 18);

        g2.setColor(mau.darker());
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(x, y, TABLE_W, TABLE_H, 18, 18);

        g2.setColor(Color.WHITE);
        g2.setFont(Theme.FONT_MENU.deriveFont(16f));
        drawCenteredString(g2, ban.getTenBan(), x, y + 6, TABLE_W, 20);

        g2.setFont(Theme.FONT_THUONG.deriveFont(12f));
        drawCenteredString(g2, ban.getSucChua() + " chỗ", x, y + 27, TABLE_W, 16);

        g2.setFont(Theme.FONT_MENU.deriveFont(12f));
        drawCenteredString(g2, nhanTrangThai(ban.getTrangThai()), x, y + 47, TABLE_W, 16);

        DatBan datBan = datBanTheoBanId.get(ban.getBanId());
        if ("DaDatTruoc".equals(ban.getTrangThai()) && datBan != null) {
            int maxTextW = TABLE_W - 12;

            g2.setFont(Theme.FONT_THUONG.deriveFont(11f));
            drawCenteredString(g2, rutGon(g2, datBan.getTenKhach(), maxTextW), x, y + 68, TABLE_W, 15);
            drawCenteredString(g2, rutGon(g2, datBan.getSoDienThoai(), maxTextW), x, y + 85, TABLE_W, 15);

            String gioHen = datBan.getThoiGianDat() != null
                    ? datBan.getThoiGianDat().format(DINH_DANG_GIO_HEN) : "";
            drawCenteredString(g2, rutGon(g2, gioHen, maxTextW), x, y + 102, TABLE_W, 15);
        }
    }

    private void drawCenteredString(Graphics2D g2, String text, int x, int y, int width, int height) {
        FontMetrics fm = g2.getFontMetrics();
        int textX = x + (width - fm.stringWidth(text)) / 2;
        int textY = y + ((height - fm.getHeight()) / 2) + fm.getAscent();
        g2.drawString(text, textX, textY);
    }

    /** Rút gọn văn bản bằng dấu "..." nếu vượt quá bề rộng cho phép, tránh chữ bị cắt/tràn card. */
    private String rutGon(Graphics2D g2, String text, int maxWidth) {
        if (text == null) {
            return "";
        }
        FontMetrics fm = g2.getFontMetrics();
        if (fm.stringWidth(text) <= maxWidth) {
            return text;
        }
        String rutGon = text;
        while (rutGon.length() > 1 && fm.stringWidth(rutGon + "...") > maxWidth) {
            rutGon = rutGon.substring(0, rutGon.length() - 1);
        }
        return rutGon + "...";
    }
}
