package com.qlcafe.view.revenue;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/** Biểu đồ tròn đơn giản vẽ bằng Graphics2D - không phụ thuộc thư viện ngoài. */
public class BieuDoTronPanel extends JPanel {

    private static final Color[] BANG_MAU = {
            new Color(139, 94, 60), new Color(196, 149, 88), new Color(94, 140, 111),
            new Color(197, 106, 84), new Color(120, 111, 166), new Color(88, 148, 176),
            new Color(214, 178, 92), new Color(163, 92, 128)
    };
    private static final NumberFormat DINH_DANG_PHAN_TRAM = NumberFormat.getPercentInstance(new Locale("vi", "VN"));

    private List<String> nhan = List.of();
    private List<Double> giaTri = List.of();

    public BieuDoTronPanel() {
        setOpaque(false);
        setPreferredSize(new Dimension(0, 240));
        DINH_DANG_PHAN_TRAM.setMaximumFractionDigits(1);
    }

    public void setDuLieu(List<String> nhan, List<Double> giaTri) {
        this.nhan = nhan;
        this.giaTri = giaTri;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (nhan.isEmpty()) {
            g2.setColor(Color.GRAY);
            g2.drawString("Không có dữ liệu để hiển thị", 20, getHeight() / 2);
            g2.dispose();
            return;
        }

        double tong = giaTri.stream().mapToDouble(Double::doubleValue).sum();
        if (tong <= 0) tong = 1;

        int duongKinh = Math.min(getHeight() - 20, getWidth() / 2 - 20);
        duongKinh = Math.max(duongKinh, 60);
        int x = 20, y = (getHeight() - duongKinh) / 2;

        double gocBatDau = 0;
        for (int i = 0; i < giaTri.size(); i++) {
            double phan = giaTri.get(i) / tong;
            double gocQuet = phan * 360.0;

            g2.setColor(BANG_MAU[i % BANG_MAU.length]);
            g2.fillArc(x, y, duongKinh, duongKinh, (int) Math.round(gocBatDau), (int) Math.round(gocQuet) + 1);

            gocBatDau += gocQuet;
        }

        int legendX = x + duongKinh + 30;
        int legendY = y;
        g2.setFont(g2.getFont().deriveFont(12f));

        for (int i = 0; i < nhan.size(); i++) {
            double phan = giaTri.get(i) / tong;

            g2.setColor(BANG_MAU[i % BANG_MAU.length]);
            g2.fillRect(legendX, legendY, 14, 14);

            g2.setColor(new Color(40, 30, 25));
            String text = nhan.get(i) + " (" + DINH_DANG_PHAN_TRAM.format(phan) + ")";
            g2.drawString(text, legendX + 20, legendY + 12);

            legendY += 22;
        }

        g2.dispose();
    }
}
