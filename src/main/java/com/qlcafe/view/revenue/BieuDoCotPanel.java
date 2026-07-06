package com.qlcafe.view.revenue;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/** Biểu đồ cột đơn giản vẽ bằng Graphics2D - không phụ thuộc thư viện ngoài. */
public class BieuDoCotPanel extends JPanel {

    private static final Color MAU_COT = new Color(139, 94, 60);
    private static final Color MAU_TRUC = new Color(120, 120, 120);
    private static final NumberFormat DINH_DANG_SO = NumberFormat.getInstance(new Locale("vi", "VN"));

    private List<String> nhan = List.of();
    private List<Double> giaTri = List.of();

    public BieuDoCotPanel() {
        setOpaque(false);
        setPreferredSize(new Dimension(0, 220));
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

        int width = getWidth();
        int height = getHeight();
        int leTrai = 70, leDuoi = 40, leTren = 20, lePhai = 20;

        if (nhan.isEmpty()) {
            g2.setColor(MAU_TRUC);
            g2.drawString("Không có dữ liệu để hiển thị", leTrai, height / 2);
            g2.dispose();
            return;
        }

        double max = giaTri.stream().mapToDouble(Double::doubleValue).max().orElse(1);
        if (max <= 0) max = 1;

        int khuVucRong = width - leTrai - lePhai;
        int khuVucCao = height - leTren - leDuoi;

        g2.setColor(MAU_TRUC);
        g2.drawLine(leTrai, leTren, leTrai, leTren + khuVucCao);
        g2.drawLine(leTrai, leTren + khuVucCao, leTrai + khuVucRong, leTren + khuVucCao);

        int soCot = nhan.size();
        int rongCot = Math.max(10, khuVucRong / Math.max(1, soCot) - 12);

        for (int i = 0; i < soCot; i++) {
            double gt = giaTri.get(i);
            int caoCot = (int) Math.round((gt / max) * (khuVucCao - 10));
            int x = leTrai + i * (khuVucRong / soCot) + ((khuVucRong / soCot) - rongCot) / 2;
            int y = leTren + khuVucCao - caoCot;

            g2.setColor(MAU_COT);
            g2.fillRoundRect(x, y, rongCot, caoCot, 6, 6);

            g2.setColor(new Color(60, 40, 30));
            g2.setFont(g2.getFont().deriveFont(10f));
            String nhanText = nhan.get(i);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(nhanText, x + rongCot / 2 - fm.stringWidth(nhanText) / 2, leTren + khuVucCao + 15);

            String giaTriText = DINH_DANG_SO.format(gt);
            int wGt = fm.stringWidth(giaTriText);
            g2.drawString(giaTriText, x + rongCot / 2 - wGt / 2, y - 4);
        }

        g2.dispose();
    }
}
